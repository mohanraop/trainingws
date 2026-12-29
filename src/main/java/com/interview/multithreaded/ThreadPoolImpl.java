package com.interview.multithreaded;

import java.util.ArrayDeque;
import java.util.Queue;

class ThreadPool {

    public Thread run(Runnable runnable) {
        Thread t = new Thread(runnable);
        t.start();
        return t;
    }
}

/**
 * Facebook interview question
 * Implement a non block run which takes as many runnables as given but only
 * runs a specified number of threads.
 * You can also update maxSize in between which will change number of threads executing
 * http://tutorials.jenkov.com/java-concurrency/thread-pools.html
 *
 * Solution: all state (waiting queue, running count, max size) is guarded by one monitor. Work is dispatched
 * on events only: when a task is submitted, when the max size changes and when a running task finishes.
 * No dispatcher thread busy-waits for a free slot.
 */
public class ThreadPoolImpl {

    private final ThreadPool threadPool;
    private final Object monitor = new Object();
    private final Queue<Runnable> waitingTasks = new ArrayDeque<>();
    private int maxSize;
    private int currentSize = 0;

    public ThreadPoolImpl(int size, ThreadPool threadPool) {
        if (size < 0) {
            throw new IllegalArgumentException("size must not be negative: " + size);
        }
        maxSize = size;
        this.threadPool = threadPool;
    }

    /**
     * Changes the number of tasks allowed to run at once. Lowering it does not stop running tasks;
     * 0 pauses dispatching until it is raised again.
     */
    public void setMax(int size) {
        if (size < 0) {
            throw new IllegalArgumentException("size must not be negative: " + size);
        }
        System.out.println("Setting max size " + size);
        synchronized (monitor) {
            maxSize = size;
            dispatch();
        }
    }

    /** Non-blocking: queues the task and starts it right away if a slot is free. */
    public void run(Runnable task) {
        synchronized (monitor) {
            waitingTasks.offer(task);
            dispatch();
        }
    }

    /** Must be called while holding the monitor. */
    private void dispatch() {
        while (currentSize < maxSize && !waitingTasks.isEmpty()) {
            Runnable task = waitingTasks.poll();
            currentSize++;
            threadPool.run(() -> {
                try {
                    task.run();
                } finally {
                    synchronized (monitor) {
                        currentSize--;
                        dispatch();
                    }
                }
            });
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ThreadPool threadPool = new ThreadPool();
        ThreadPoolImpl impl = new ThreadPoolImpl(4, threadPool);
        int i;
        for (i = 0; i < 10; i++) {
            impl.run(new MyRunnable(i));
        }
        Thread.sleep(5000);
        impl.setMax(0);
        Thread.sleep(10000);
        impl.setMax(6);
        for (; i < 15; i++) {
            impl.run(new MyRunnable(i));
        }
    }
}

class MyRunnable implements Runnable {
    private final int index;

    MyRunnable(int index) {
        this.index = index;
    }

    @Override
    public void run() {
        System.out.println("Start of index " + index);
        try {
            Thread.sleep(3000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            System.out.println("Interrupted " + index);
        }
        System.out.println("End of index " + index);
    }
}
