package com.corejava.basic;

import java.util.List;

/** Shows that {@link Boolean} sorts with {@code false} before {@code true}. */
public class BooleanSort {
    public static void main(String[] args) {
        List<Boolean> bl = List.of(false, false, false, true, false, true);
        System.out.println("before sorting");
        bl.forEach(System.out::println);
        System.out.println("after sorting");
        bl.stream().sorted().forEach(System.out::println);
    }
}
