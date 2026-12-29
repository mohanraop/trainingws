package com.corejava.threads;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/** {@code tryLock()} gives up immediately when the lock is busy; {@code lock()} waits for it. */
public class ReentrantLockEx {
    private final Lock lock = new ReentrantLock();
    private int i = 0; // guarded by lock

    public void increment() {
        if (lock.tryLock()) {
            try {
                System.out.println((++i) + "  " + Thread.currentThread().getName());
            } finally {
                lock.unlock();
            }
        } else {
            System.out.println(Thread.currentThread().getName() + " did not acquire the lock");
        }
    }

    public void lockIncrement() {
        lock.lock(); // outside try: if lock() failed, finally must not unlock a lock we do not hold
        try {
            System.out.println((++i) + "  " + Thread.currentThread().getName());
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        ExecutorService es = Executors.newFixedThreadPool(20);
        ReentrantLockEx rle = new ReentrantLockEx();
        for (int n = 0; n < 30; n++) {
            if (n % 2 == 0) {
                es.execute(rle::increment);
            } else {
                es.execute(rle::lockIncrement);
            }
        }
        es.shutdown();
        es.awaitTermination(10, TimeUnit.SECONDS);
        System.out.println("Completed");
    }
}
