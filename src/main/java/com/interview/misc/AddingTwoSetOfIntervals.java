package com.interview.misc;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Merge two sets of intervals into one set of non-overlapping intervals.
 * <p>
 * Sort both sets by start, then walk them like the merge step of merge sort, always taking the interval with the
 * smaller start and either extending the current merged interval or starting a new one.
 * <p>
 * Time complexity O(n log n + m log m), space complexity O(n + m) for the result.
 */
public class AddingTwoSetOfIntervals {

    public record Pair(int low, int high) implements Comparable<Pair> {
        @Override
        public int compareTo(Pair o) {
            return Integer.compare(low, o.low);
        }

        @Override
        public String toString() {
            return low + " " + high;
        }
    }

    /**
     * Returns the merged intervals. The input arrays are sorted in place.
     */
    public List<Pair> combineInterval(Pair[] arr1, Pair[] arr2) {
        Arrays.sort(arr1);
        Arrays.sort(arr2);

        List<Pair> result = new ArrayList<>();
        int i = 0;
        int j = 0;
        Pair current = null;
        while (i < arr1.length || j < arr2.length) {
            Pair next;
            if (j == arr2.length || (i < arr1.length && arr1[i].low() <= arr2[j].low())) {
                next = arr1[i++];
            } else {
                next = arr2[j++];
            }
            if (current != null && next.low() <= current.high()) {
                current = new Pair(current.low(), Math.max(current.high(), next.high()));
            } else {
                if (current != null) {
                    result.add(current);
                }
                current = next;
            }
        }
        if (current != null) {
            result.add(current);
        }
        return result;
    }

    public static void main(String[] args) {
        Pair[] arr1 = {new Pair(1, 3), new Pair(4, 6), new Pair(9, 15), new Pair(14, 18)};
        Pair[] arr2 = {new Pair(2, 4), new Pair(7, 8), new Pair(11, 13)};
        AddingTwoSetOfIntervals ats = new AddingTwoSetOfIntervals();
        System.out.println(ats.combineInterval(arr1, arr2));
    }
}
