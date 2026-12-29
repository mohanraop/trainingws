package com.corejava.ds.sorting;

import java.util.List;

/**
 * Selection sort: each pass selects the minimum of the unsorted suffix and swaps it into place.
 * Always O(n^2) comparisons, at most n-1 swaps, O(1) space. Not stable.
 */
public class SelectionSort implements Sortting {

    public static void main(String[] args) {
        List<Integer> list = Sortting.sampleList();
        new SelectionSort().sort(list);
        Sortting.print(list);
    }

    @Override
    public void sort(List<Integer> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(j) < list.get(minIndex)) {
                    minIndex = j;
                }
            }
            // No early exit here: the minimum already being in place says nothing about the rest of the list.
            if (minIndex != i) {
                list.set(i, list.set(minIndex, list.get(i))); // swap
            }
            Sortting.printRound("round=" + (i + 1), list);
        }
    }
}
