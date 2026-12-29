package com.interview.multithreaded;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/**
 * Given a queue which gets millions of messages. Message is of form <Domain,Update>.
 * You have 10000 domain tables. Also you have 50 worker threads. You can only get
 * data from front of the queue. Threads get data from the front and then update the
 * domain table. If work is being done on domain table you cannot apply another update.
 * Update should also be applied sequentially. So an update coming later on should not
 * be applied before an update coming sooner.
 *
 * Solution
 * <ul>
 *   <li>Taking a message from the front and deciding what to do with it happens under one fetch lock, so
 *       messages are handled in queue order.</li>
 *   <li>If the domain is free the worker locks it and applies the update. If it is busy the message is parked
 *       in a per-domain pending queue (FIFO) for the worker that holds the domain.</li>
 *   <li>The holder applies its update, then drains that domain's pending queue. "Pending queue is empty, so
 *       release the domain" is done atomically (under the same state lock used for parking), so no message can
 *       be parked after the final check and then stranded.</li>
 * </ul>
 */
public class SingleQueueDomainTableUpdate {

    public static void main(String[] args) throws InterruptedException {
        final int domains = 20;
        final int updatesPerDomain = 500;
        BlockingQueue<Data> source = new LinkedBlockingQueue<>();
        for (int i = 0; i < updatesPerDomain; i++) {
            for (int d = 0; d < domains; d++) {
                source.add(new Data("domain" + d, String.valueOf(i)));
            }
        }

        CountDownLatch applied = new CountDownLatch(domains * updatesPerDomain);
        Map<String, List<String>> tables = new ConcurrentHashMap<>();
        Set<String> busy = ConcurrentHashMap.newKeySet();
        DatabaseLayer db = (domain, update) -> {
            if (!busy.add(domain)) {
                throw new IllegalStateException("Concurrent update on " + domain);
            }
            tables.computeIfAbsent(domain, d -> new ArrayList<>()).add(update);
            busy.remove(domain);
            applied.countDown();
        };

        QueueManager mgr = new QueueManager(source::take, new InMemoryDomainLock());
        ThreadPoolManager pool = new ThreadPoolManager(50, mgr, db);
        boolean finished = applied.await(30, TimeUnit.SECONDS);
        pool.shutdown();

        boolean inOrder = tables.values().stream().allMatch(updates -> {
            for (int i = 0; i < updates.size(); i++) {
                if (!updates.get(i).equals(String.valueOf(i))) {
                    return false;
                }
            }
            return updates.size() == updatesPerDomain;
        });
        System.out.println("All updates applied: " + finished + ", every domain in order: " + inOrder);
    }
}

record Data(String domain, String update) {
}

/** Not thread-safe by itself: {@link QueueManager} calls it only while holding its state lock. */
interface DomainLock {
    /** @return true if the domain was free and is now locked by the caller */
    boolean acquireLock(String domain);
    boolean releaseLock(String domain);
    boolean isLocked(String domain);
}

class InMemoryDomainLock implements DomainLock {
    private final Set<String> locked = new HashSet<>();

    @Override
    public boolean acquireLock(String domain) {
        return locked.add(domain);
    }

    @Override
    public boolean releaseLock(String domain) {
        return locked.remove(domain);
    }

    @Override
    public boolean isLocked(String domain) {
        return locked.contains(domain);
    }
}

class ThreadPoolManager {
    private final ExecutorService workers;

    ThreadPoolManager(int numOfThreads, QueueManager mgr, DatabaseLayer databaseLayer) {
        workers = Executors.newFixedThreadPool(numOfThreads);
        for (int i = 0; i < numOfThreads; i++) {
            workers.execute(new ThreadWorker(mgr, databaseLayer));
        }
    }

    void shutdown() {
        workers.shutdownNow();
    }
}

interface DatabaseLayer {
    void applyUpdates(String domain, String update);
}

class ThreadWorker implements Runnable {

    private final QueueManager mgr;
    private final DatabaseLayer databaseLayer;

    ThreadWorker(QueueManager mgr, DatabaseLayer databaseLayer) {
        this.mgr = mgr;
        this.databaseLayer = databaseLayer;
    }

    @Override
    public void run() {
        try {
            while (!Thread.currentThread().isInterrupted()) {
                Pair p = mgr.getDataFromFrontOfQueue();
                if (!p.yourLock()) {
                    // parked for the worker currently holding this domain
                    continue;
                }
                String domain = p.data().domain();
                Data data = p.data();
                while (data != null) {
                    databaseLayer.applyUpdates(domain, data.update());
                    data = mgr.nextPendingOrRelease(domain);
                }
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

interface QueueHandle {
    //this is a blocking call. If there is no data in the queue it just waits for data to be available
    Data getNextData() throws InterruptedException;
}

record Pair(Data data, boolean yourLock) {
}

class QueueManager {
    private final QueueHandle queueHandle;
    private final DomainLock domainLock;
    /** Guarded by stateLock. */
    private final Map<String, Queue<Data>> pending = new HashMap<>();
    private final Object fetchLock = new Object();
    private final Object stateLock = new Object();

    QueueManager(QueueHandle queueHandle, DomainLock domainLock) {
        this.queueHandle = queueHandle;
        this.domainLock = domainLock;
    }

    /**
     * Takes the next message and either locks its domain for the caller or parks it for the current holder.
     * Holding fetchLock keeps messages in queue order; stateLock is held only briefly so holders can
     * release domains while another thread is blocked waiting for data.
     */
    Pair getDataFromFrontOfQueue() throws InterruptedException {
        synchronized (fetchLock) {
            Data data = queueHandle.getNextData();
            synchronized (stateLock) {
                if (domainLock.acquireLock(data.domain())) {
                    return new Pair(data, true);
                }
                pending.computeIfAbsent(data.domain(), d -> new ArrayDeque<>()).add(data);
                return new Pair(data, false);
            }
        }
    }

    /**
     * @return the next parked update for a domain the caller holds, or null after releasing the domain
     */
    Data nextPendingOrRelease(String domain) {
        synchronized (stateLock) {
            Queue<Data> queue = pending.get(domain);
            Data next = queue == null ? null : queue.poll();
            if (next == null) {
                pending.remove(domain);
                domainLock.releaseLock(domain);
            }
            return next;
        }
    }
}
