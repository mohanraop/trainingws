package com.corejava.threads;

import java.util.concurrent.BrokenBarrierException;
import java.util.concurrent.CyclicBarrier;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Two {@link CyclicBarrier}s split work into phases: no thread cleans a cage until all have released their
 * animal, and none adds food until all have cleaned. The barriers reset, so 10 tasks run as two groups of 5.
 */
public class CyclicBarrierEx {

    public void execute(CyclicBarrier cb1, CyclicBarrier cb2) {
        try {
            releaseAnimal();
            cb1.await();
            cleanCage();
            cb2.await();
            addingFood();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } catch (BrokenBarrierException e) {
            System.out.println("Barrier broken: " + e);
        }
    }

    private void releaseAnimal() {
        System.out.println("Animal released by " + Thread.currentThread().getName());
    }

    private void cleanCage() {
        System.out.println("Cleaning Cage by " + Thread.currentThread().getName());
    }

    private void addingFood() {
        System.out.println("Adding food by " + Thread.currentThread().getName());
    }

    public static void main(String[] args) {
        int numOfThread = 5;
        CyclicBarrierEx example = new CyclicBarrierEx();
        CyclicBarrier cb1 = new CyclicBarrier(numOfThread);
        CyclicBarrier cb2 = new CyclicBarrier(numOfThread);

        // the pool size must equal the barrier parties, otherwise waiting tasks would starve the pool
        try (ExecutorService es = Executors.newFixedThreadPool(numOfThread)) {
            for (int i = 0; i < 2 * numOfThread; i++) {
                es.submit(() -> example.execute(cb1, cb2));
            }
        } // close() waits for all tasks
        System.out.println("exiting from main");
    }
}
