package com.corejava.collection;

import java.util.List;
import java.util.stream.Stream;

/** {@code flatMap} flattens a stream of collections into a single stream of elements. */
public class FlatMap {

    public static void main(String[] args) {
        List<List<Integer>> nested = List.of(List.of(1, 2), List.of(3, 4), List.of());
        List<Integer> flat = nested.stream().flatMap(List::stream).toList();
        System.out.println(nested + " -> " + flat);

        List<String> words = Stream.of("hello world", "flat map")
                .flatMap(line -> Stream.of(line.split(" ")))
                .toList();
        System.out.println(words);
    }
}
