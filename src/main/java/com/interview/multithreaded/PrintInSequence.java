package com.interview.multithreaded;

import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/**
 * A class that has 5 threads - two to increment the myVar variable, two to decrement the myVar variable and one to print the value of myVar.
 * Implement increment(), decrement() and printVar() methods such that the following series is printed:
 * 0 1 2 3 4 5 4 3 2 1 0 1 2 3 4 5 4 3 2 1 ... (repeating)
 *
 * Solution: one lock with one condition. Each method waits until it is "its turn"
 * (print after every change; increment while rising; decrement while falling), does its step and
 * wakes the others with signalAll. Threads block instead of spinning.
 */
public class PrintInSequence {

    private static final int MAX = 5;

    private final ReentrantLock lock = new ReentrantLock();
    private final Condition turnChanged = lock.newCondition();
    private int val = 0;
    private boolean shouldPrint = true;
    private boolean isIncreasing = true;

    public void increment() throws InterruptedException {
        lock.lockInterruptibly();
        try {
            while (shouldPrint || !isIncreasing) {
                turnChanged.await();
            }
            val++;
            if (val == MAX) {
                isIncreasing = false;
            }
            shouldPrint = true;
            turnChanged.signalAll();
        } finally {
            lock.unlock();
        }
    }

    public void decrement() throws InterruptedException {
        lock.lockInterruptibly();
        try {
            while (shouldPrint || isIncreasing) {
                turnChanged.await();
            }
            val--;
            if (val == 0) {
                isIncreasing = true;
            }
            shouldPrint = true;
            turnChanged.signalAll();
        } finally {
            lock.unlock();
        }
    }

    public void printVar() throws InterruptedException {
        lock.lockInterruptibly();
        try {
            while (!shouldPrint) {
                turnChanged.await();
            }
            System.out.print(val + " ");
            shouldPrint = false;
            turnChanged.signalAll();
        } finally {
            lock.unlock();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        PrintInSequence printInSequence = new PrintInSequence();
        Thread[] workers = {
                new Thread(printInSequence::runIncrement),
                new Thread(printInSequence::runIncrement),
                new Thread(printInSequence::runDecrement),
                new Thread(printInSequence::runDecrement)
        };
        for (Thread t : workers) {
            t.start();
        }
        // the printer prints three full cycles, then everything is stopped
        Thread printer = new Thread(() -> printInSequence.runPrint(3 * 2 * MAX + 1));
        printer.start();
        printer.join();
        System.out.println();
        for (Thread t : workers) {
            t.interrupt();
        }
    }

    private void runIncrement() {
        try {
            while (true) {
                increment();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void runPrint(int times) {
        try {
            for (int i = 0; i < times; i++) {
                printVar();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    private void runDecrement() {
        try {
            while (true) {
                decrement();
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
