package com.interview.multithreaded;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Demonstrates Java 21 virtual threads.
 * <p>
 * Virtual threads are always daemon threads, so the JVM does not wait for them: {@code main}
 * must join them (or use an executor that waits on close), or it returns before they run.
 * <p>
 * Many virtual threads run on a few platform "carrier" threads, by default one per CPU core.
 * {@code Thread.currentThread()} prints as e.g.
 * {@code VirtualThread[#22,vt-0]/runnable@ForkJoinPool-1-worker-1}; the part after {@code @}
 * is the carrier the virtual thread is currently mounted on. When a virtual thread blocks
 * (sleep, I/O, lock wait) it is unmounted and its carrier runs another virtual thread.
 */
public class VThread {

    private static final int THREAD_COUNT = 10_000;

    public static void main(String[] args) throws InterruptedException {
        namedVirtualThreads();
        System.out.println();
        tenThousandVirtualThreads();
    }

    /** Starts 10 named virtual threads and joins them. */
    static void namedVirtualThreads() throws InterruptedException {
        System.out.println("=== 10 named virtual threads ===");
        Thread.Builder builder = Thread.ofVirtual().name("vt-", 0);

        List<Thread> threads = new ArrayList<>();
        for (int i = 0; i < 10; i++) {
            threads.add(builder.start(() ->
                    System.out.println("Name: " + Thread.currentThread().getName()
                            + ", running as: " + Thread.currentThread())));
        }

        for (Thread t : threads) {
            t.join();
        }
    }

    /**
     * Starts 10,000 virtual threads that each block for 1 second, then reports how many carrier
     * threads ran them and how long it took.
     * <p>
     * Because a sleeping virtual thread frees its carrier, all 10,000 sleeps overlap and the
     * whole run takes about 1 second on a handful of carriers. The same work on a fixed pool of
     * 8 platform threads would take 10,000 / 8 = 1,250 seconds.
     */
    static void tenThousandVirtualThreads() {
        System.out.println("=== " + THREAD_COUNT + " virtual threads, each sleeping 1 second ===");
        Set<String> carriers = ConcurrentHashMap.newKeySet();
        AtomicInteger completed = new AtomicInteger();

        long start = System.nanoTime();
        // close() at the end of the try block waits for every task to finish.
        try (var executor = Executors.newVirtualThreadPerTaskExecutor()) {
            for (int i = 0; i < THREAD_COUNT; i++) {
                executor.submit(() -> {
                    carriers.add(carrierName(Thread.currentThread()));
                    Thread.sleep(1_000);   // blocks: this virtual thread unmounts from its carrier
                    completed.incrementAndGet();
                    return null;           // Callable, so sleep's InterruptedException is allowed
                });
            }
        }
        long elapsedMs = (System.nanoTime() - start) / 1_000_000;

        System.out.println("CPU cores:            " + Runtime.getRuntime().availableProcessors());
        System.out.println("Virtual threads run:  " + completed.get());
        System.out.println("Carrier threads used: " + carriers.size() + " " + carriers);
        System.out.println("Total time:           " + elapsedMs + " ms");
    }

    /** Extracts the carrier name from a virtual thread's toString, e.g. "ForkJoinPool-1-worker-1". */
    private static String carrierName(Thread thread) {
        String s = thread.toString();
        int at = s.indexOf('@');
        return at >= 0 ? s.substring(at + 1) : "unmounted";
    }
}
