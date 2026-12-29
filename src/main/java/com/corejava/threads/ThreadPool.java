package com.corejava.threads;

import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;

/**
 * A minimal hand-rolled fixed-size thread pool: N worker threads take tasks from a shared
 * {@link BlockingQueue}. {@link #shutdown()} lets already-queued tasks finish, then stops the workers
 * by enqueueing one "poison pill" per worker.
 */
public class ThreadPool {

    private static final int DEFAULT_SIZE = 10;
    private static final Runnable POISON_PILL = () -> { };

    private final PoolWorker[] workers;
    private final BlockingQueue<Runnable> lbq = new LinkedBlockingQueue<>();
    private volatile boolean shutdown;

    public ThreadPool(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("size must be positive: " + size);
        }
        workers = new PoolWorker[size];
        startAllWorkers();
    }

    public ThreadPool() {
        this(DEFAULT_SIZE);
    }

    private void startAllWorkers() {
        for (int i = 0; i < workers.length; i++) {
            workers[i] = new PoolWorker("pool-worker-" + i);
            workers[i].start();
        }
    }

    public synchronized void execute(Runnable task) {
        if (task == null) {
            throw new NullPointerException("task");
        }
        if (shutdown) {
            throw new RejectedExecutionException("pool is shut down");
        }
        lbq.add(task);
    }

    /** Stops accepting tasks; workers exit after draining the tasks queued before this call. */
    public synchronized void shutdown() {
        if (shutdown) {
            return;
        }
        shutdown = true;
        for (int i = 0; i < workers.length; i++) {
            lbq.add(POISON_PILL);
        }
    }

    /** Waits for every worker to exit (call after {@link #shutdown()}). */
    public void awaitTermination() throws InterruptedException {
        for (PoolWorker worker : workers) {
            worker.join();
        }
    }

    private class PoolWorker extends Thread {
        PoolWorker(String name) {
            super(name);
        }

        @Override
        public void run() {
            while (true) {
                Runnable task;
                try {
                    task = lbq.take(); // blocks without busy waiting
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    return;
                }
                if (task == POISON_PILL) {
                    return;
                }
                // If we don't catch RuntimeException, a failing task would kill this worker thread.
                try {
                    task.run();
                } catch (RuntimeException e) {
                    System.out.println(getName() + ": task failed: " + e);
                }
            }
        }
    }

    static class Task implements Runnable {

        private final int num;

        public Task(int n) {
            num = n;
        }

        @Override
        public void run() {
            System.out.println("Task " + num + " is running on " + Thread.currentThread().getName());
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ThreadPool pool = new ThreadPool(7);
        for (int i = 0; i < 5; i++) {
            pool.execute(new Task(i));
        }
        pool.shutdown();
        pool.awaitTermination();
        System.out.println("All workers stopped");
    }
}
