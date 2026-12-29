package com.interview.multithreaded;

import java.util.Optional;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicIntegerArray;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * Date 06/25/2015
 * @author tusrao
 *
 * Bounded blocking queue backed by a circular array, guarded by one {@link ReentrantLock}
 * with two conditions (classic producer/consumer).
 * <ol>
 *   <li>If the queue is empty, {@code poll} waits (up to the timeout) until an item is available.</li>
 *   <li>If the queue is full, {@code offer} waits (up to the timeout) until space is available.</li>
 * </ol>
 * Both operations are O(1).
 */
public class BoundedBlockingQueue<T> {

    private final Object[] items;
    private int takeIndex;
    private int putIndex;
    private int count;

    private final ReentrantLock lock = new ReentrantLock();
    private final Condition notEmpty = lock.newCondition();
    private final Condition notFull = lock.newCondition();

    /**
     * @param size capacity of the queue, must be positive
     */
    public BoundedBlockingQueue(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("size must be positive: " + size);
        }
        items = new Object[size];
    }

    /**
     * Polls an item from the queue, waiting up to the timeout if the queue is empty.
     * @return the item, or {@link Optional#empty()} if the timeout elapsed first
     */
    public Optional<T> poll(long timeout, TimeUnit timeUnit) throws InterruptedException {
        long nanosLeft = timeUnit.toNanos(timeout);
        lock.lockInterruptibly();
        try {
            // Loop guards against spurious wake-ups and against another consumer taking the item first.
            while (count == 0) {
                if (nanosLeft <= 0) {
                    return Optional.empty();
                }
                nanosLeft = notEmpty.awaitNanos(nanosLeft);
            }
            T t = dequeue();
            notFull.signal();
            return Optional.of(t);
        } finally {
            lock.unlock();
        }
    }

    /**
     * Offers an item to the queue, waiting up to the timeout if the queue is full.
     * @return true if the item was added, false if the timeout elapsed first
     */
    public boolean offer(T t, long timeout, TimeUnit timeUnit) throws InterruptedException {
        if (t == null) {
            throw new IllegalArgumentException("null items are not allowed");
        }
        long nanosLeft = timeUnit.toNanos(timeout);
        lock.lockInterruptibly();
        try {
            while (count == items.length) {
                if (nanosLeft <= 0) {
                    return false;
                }
                nanosLeft = notFull.awaitNanos(nanosLeft);
            }
            enqueue(t);
            notEmpty.signal();
            return true;
        } finally {
            lock.unlock();
        }
    }

    private void enqueue(T t) {
        items[putIndex] = t;
        if (++putIndex == items.length) {
            putIndex = 0;
        }
        count++;
    }

    @SuppressWarnings("unchecked")
    private T dequeue() {
        T t = (T) items[takeIndex];
        items[takeIndex] = null;
        if (++takeIndex == items.length) {
            takeIndex = 0;
        }
        count--;
        return t;
    }

    public static void main(String[] args) throws Exception {
        verifyQueueWorks();
    }

    /**
     * 10 producers offer every value in [0, TOTAL) once, 10 consumers poll them; every value must be
     * seen exactly once.
     */
    public static void verifyQueueWorks() throws Exception {
        final int total = 10_000;
        BoundedBlockingQueue<Integer> queue = new BoundedBlockingQueue<>(30);
        AtomicIntegerArray seen = new AtomicIntegerArray(total);
        CountDownLatch consumed = new CountDownLatch(total);

        try (ExecutorService writers = Executors.newFixedThreadPool(10);
             ExecutorService readers = Executors.newFixedThreadPool(10)) {
            try {
                for (int i = 0; i < total; i++) {
                    int val = i;
                    writers.execute(() -> {
                        try {
                            while (!queue.offer(val, ThreadLocalRandom.current().nextInt(1, 101), TimeUnit.MILLISECONDS)) {
                                // retry until there is room
                            }
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    });
                }
                for (int i = 0; i < 10; i++) {
                    readers.execute(() -> {
                        try {
                            while (!Thread.currentThread().isInterrupted()) {
                                queue.poll(ThreadLocalRandom.current().nextInt(1, 1001), TimeUnit.MILLISECONDS)
                                        .ifPresent(v -> {
                                            seen.incrementAndGet(v);
                                            consumed.countDown();
                                        });
                            }
                        } catch (InterruptedException e) {
                            Thread.currentThread().interrupt();
                        }
                    });
                }

                if (!consumed.await(30, TimeUnit.SECONDS)) {
                    throw new IllegalStateException("Timed out; still waiting for " + consumed.getCount() + " items");
                }
            } finally {
                // consumers loop until interrupted; stop both pools so close() does not wait forever
                readers.shutdownNow();
                writers.shutdownNow();
            }
        }

        for (int i = 0; i < total; i++) {
            if (seen.get(i) != 1) {
                throw new IllegalStateException("Value " + i + " seen " + seen.get(i) + " times");
            }
        }
        System.out.println("All " + total + " items were transferred exactly once");
    }
}
