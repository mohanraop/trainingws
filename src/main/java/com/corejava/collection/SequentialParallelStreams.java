package com.corejava.collection;

import java.util.List;
import java.util.stream.IntStream;

/** Compares wall-clock time of a sequential and a parallel stream over a blocking (1s sleep) task. */
public class SequentialParallelStreams {
    public static void main(String[] args) {
        System.out.println("Available processors=" + Runtime.getRuntime().availableProcessors());
        List<Integer> is = IntStream.rangeClosed(1, 10).boxed().toList();

        System.out.println("Sequential process");
        long startMs = System.currentTimeMillis();
        is.stream().forEach(i -> {
            sleepOneSecond();
            System.out.println(i);
        });
        System.out.println("Time taken in sequential process(ms)=" + (System.currentTimeMillis() - startMs));

        System.out.println("Parallel process");
        startMs = System.currentTimeMillis();
        is.parallelStream().forEach(i -> {
            sleepOneSecond();
            System.out.println(i + " " + Thread.currentThread().getName());
        });
        System.out.println("Time taken in parallel process(ms)=" + (System.currentTimeMillis() - startMs));
    }

    private static void sleepOneSecond() {
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
