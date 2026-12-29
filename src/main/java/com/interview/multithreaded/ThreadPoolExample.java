package com.interview.multithreaded;

import java.util.concurrent.Callable;
import java.util.concurrent.CompletionService;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/**
 * Demonstrates {@link CompletionService}: tasks are submitted to a fixed pool of 5 threads and their results
 * are consumed in completion order (not submission order) via {@code take()}.
 */
public class ThreadPoolExample {

    private static final int TASKS = 20;

    public void doWork() throws Exception {
        try (ExecutorService threadPool = Executors.newFixedThreadPool(5)) {
            CompletionService<String> completionService = new ExecutorCompletionService<>(threadPool);
            for (int i = 0; i < TASKS; i++) {
                completionService.submit(new Count10(i));
            }
            for (int i = 0; i < TASKS; i++) {
                System.out.println(completionService.take().get());
            }
        } // close() shuts the pool down; previously the pool was never shut down and the JVM never exited
    }

    public static void main(String[] args) throws Exception {
        new ThreadPoolExample().doWork();
    }
}

class Count10 implements Callable<String> {

    private final int index;

    Count10(int index) {
        this.index = index;
    }

    @Override
    public String call() throws InterruptedException {
        System.out.println("Before sleep " + index);
        // varying sleep times make the out-of-order completion visible
        Thread.sleep(500L + (index % 5) * 200L);
        System.out.println("After sleep " + index);
        return "Done" + index;
    }
}
