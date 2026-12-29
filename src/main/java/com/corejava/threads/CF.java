package com.corejava.threads;

import java.util.concurrent.CompletableFuture;
import java.util.function.Consumer;
import java.util.function.Function;

/** CompletableFuture pipeline (supplyAsync -> thenApply -> thenAccept) plus passing functions as values. */
public class CF {
    public static void main(String[] args) {
        System.out.println("Started");

        CompletableFuture<Void> pipeline = CompletableFuture
                .supplyAsync(() -> 200)
                .thenApply(i -> i * i)
                .thenAccept(System.out::println);
        System.out.println("after apply (the pipeline runs asynchronously)");

        Function<Integer, Integer> fun = i -> i * 2;
        Consumer<Integer> con = System.out::println;
        printResult(fun, con);

        // common-pool threads are daemons: without join() main may exit before the async result prints
        pipeline.join();
    }

    private static void printResult(Function<Integer, Integer> fun, Consumer<Integer> con) {
        con.accept(fun.apply(200));
    }
}
