package com.corejava.ds.sorting;

import java.util.ArrayList;
import java.util.List;

/** Common contract for the simple in-place sorting demos in this package. */
@FunctionalInterface
public interface Sortting {

    /** Sorts {@code list} in place in ascending order. */
    void sort(List<Integer> list);

    /** A fresh, mutable copy of the sample input (no shared mutable state between demos). */
    static List<Integer> sampleList() {
        return new ArrayList<>(List.of(29, 19, 32, 17, 7, 10));
    }

    static void printRound(String label, List<Integer> list) {
        System.out.println(label + ": " + list);
    }

    static void print(List<Integer> list) {
        System.out.println("Result after sorting: " + list);
    }
}
