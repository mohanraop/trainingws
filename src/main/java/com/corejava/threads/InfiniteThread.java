package com.corejava.threads;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/**
 * Visibility demo: {@code status} is deliberately NOT volatile, so the JIT may hoist the read out of the spin
 * loops and the worker may never see main's writes. Declaring it {@code volatile} fixes it.
 * The worker runs on a daemon thread and main waits with a timeout so the demo always terminates.
 */
public class InfiniteThread {
    boolean status = false; // try: volatile boolean status = false;

    public String process() {
        System.out.println("in process");
        while (!status) {
            Thread.onSpinWait();
        }
        System.out.println("step 2");
        while (status) {
            Thread.onSpinWait();
        }
        System.out.println("Bye");
        return "thank you";
    }

    public static void main(String[] args) throws ExecutionException, InterruptedException {
        ExecutorService es = Executors.newSingleThreadExecutor(r -> {
            Thread t = new Thread(r, "spinner");
            t.setDaemon(true); // a stuck spinner must not keep the JVM alive
            return t;
        });
        InfiniteThread it = new InfiniteThread();

        Future<String> f = es.submit(it::process);
        Thread.sleep(1000);
        it.status = true;
        System.out.println("started");
        Thread.sleep(1000);
        it.status = false;
        System.out.println("completed");
        es.shutdown();
        try {
            System.out.println(f.get(3, TimeUnit.SECONDS));
        } catch (TimeoutException e) {
            System.out.println("worker never observed the updates: status is not volatile");
        }
    }
}
