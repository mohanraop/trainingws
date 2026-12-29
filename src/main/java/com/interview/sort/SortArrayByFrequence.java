package com.interview.sort;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;

/**
 * http://www.geeksforgeeks.org/sort-elements-by-frequency/
 * Sorts by descending frequency; ties keep the order of each value's first occurrence.
 * O(n log n) time, O(n) space.
 */
public class SortArrayByFrequence {

    private static final class SortNode {
        int count;
        final int firstIndex;

        SortNode(int firstIndex) {
            this.firstIndex = firstIndex;
        }
    }

    public void sortByFrequence(Integer[] arr) {
        Map<Integer, SortNode> countMap = new HashMap<>();
        for (int index = 0; index < arr.length; index++) {
            final int first = index;
            countMap.computeIfAbsent(arr[index], k -> new SortNode(first)).count++;
        }
        // A comparator must return 0 for equal values, or TimSort may throw
        // "Comparison method violates its general contract".
        Comparator<Integer> byFrequency = Comparator
                .comparingInt((Integer v) -> countMap.get(v).count).reversed()
                .thenComparingInt(v -> countMap.get(v).firstIndex);
        Arrays.sort(arr, byFrequency);
    }

    public static void main(String[] args) {
        Integer[] input = {5, 2, 8, 9, 9, 9, 2};
        new SortArrayByFrequence().sortByFrequence(input);
        System.out.println(Arrays.toString(input)); // [9, 9, 9, 2, 2, 5, 8]
    }
}
