package com.corejava.collection;

import java.util.List;
import java.util.Random;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/** Filters the odd numbers of a stream and collects them into a map (e.g. n -> n*n). */
public class OddSquare {
    public void converMap(Stream<Integer> is,
                          Function<Integer, Integer> keyMapper,
                          Function<Integer, Integer> valueMapper) {
        long startNS = System.nanoTime();
        is.peek(System.out::println) // peek is like a log method
                .filter(i -> i % 2 != 0) // != 0, not == 1: a negative odd number has remainder -1
                .collect(Collectors.toMap(keyMapper, valueMapper, (first, dup) -> first))
                .forEach((k, v) -> System.out.println(k + "->" + v));
        System.out.println("Time taken in sequential process(ns)=" + (System.nanoTime() - startNS));
        // A stream can only be consumed once; using `is` again here would throw IllegalStateException.
    }

    public static void main(String[] args) {
        new OddSquare().converMap(List.of(1, 2, 3, 4, 5, 6).stream(), i -> i, i -> i * i);

        Random rd = new Random();
        // bounded so i*i cannot overflow; Stream.generate is infinite, so limit() is required
        Stream<Integer> rs = Stream.generate(() -> rd.nextInt(-1000, 1000));
        new OddSquare().converMap(rs.limit(10), i -> i, i -> i * i);
    }
}
