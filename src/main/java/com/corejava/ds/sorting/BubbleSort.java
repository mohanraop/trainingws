package com.corejava.ds.sorting;

import java.util.List;

/**
 * Bubble sort: repeatedly swaps adjacent out-of-order pairs; after pass i the last i elements are final.
 * Worst/average O(n^2), best O(n) on already sorted input (early exit when a pass makes no swap). O(1) space.
 */
public class BubbleSort implements Sortting {

    public static void main(String[] args) {
        List<Integer> list = Sortting.sampleList();
        new BubbleSort().sort(list);
        Sortting.print(list);
    }

    @Override
    public void sort(List<Integer> list) {
        int n = list.size();
        for (int i = 0; i < n - 1; i++) {
            boolean isSwapped = false;
            for (int j = 0; j < n - 1 - i; j++) {
                if (list.get(j) > list.get(j + 1)) {
                    list.set(j, list.set(j + 1, list.get(j))); // swap
                    isSwapped = true;
                }
            }
            Sortting.printRound("round=" + (i + 1), list);
            if (!isSwapped) {
                break;
            }
        }
    }
}
