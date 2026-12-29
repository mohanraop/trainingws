package com.corejava.ds.sorting;

import java.util.List;

/**
 * Insertion sort: grows a sorted prefix, shifting larger elements right to insert each new element.
 * Worst/average O(n^2), best O(n). Stable, O(1) space.
 */
public class InsertionSort implements Sortting {

    @Override
    public void sort(List<Integer> list) {
        for (int index = 1; index < list.size(); index++) {
            int current = list.get(index);
            int j = index - 1;
            while (j >= 0 && list.get(j) > current) {
                list.set(j + 1, list.get(j));
                j--;
            }
            list.set(j + 1, current);
            Sortting.printRound(index + " round", list);
        }
    }

    public static void main(String[] args) {
        List<Integer> list = Sortting.sampleList();
        new InsertionSort().sort(list);
        Sortting.print(list);
    }
}
