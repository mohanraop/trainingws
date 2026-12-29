package com.interview.binarysearch;

/**
 * http://www.careercup.com/question?id=4798365246160896
 * An arithmetic progression has exactly one missing term (not the first or the last); find it.
 * With n elements present the full progression has n intervals, so the common difference is
 * (last - first) / n. Binary search for the first index whose value differs from first + index * diff.
 * O(log n). Works for increasing and decreasing progressions.
 */
public class ArithmeticProgressionSearch {

    /** @return the missing term, or -1 if no term is missing */
    public int search(int[] input) {
        if (input.length < 2) {
            return -1;
        }
        int low = 0;
        int high = input.length - 1;
        int diff = (input[high] - input[low]) / input.length;
        while (low <= high) {
            int middle = (low + high) >>> 1;
            int expected = input[0] + middle * diff;
            if (input[middle] == expected) {
                low = middle + 1;
            } else if (input[middle - 1] == input[0] + (middle - 1) * diff) {
                // middle > 0 here because input[0] always matches
                return expected;
            } else {
                high = middle - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        ArithmeticProgressionSearch aps = new ArithmeticProgressionSearch();
        System.out.println(aps.search(new int[]{1, 7, 10, 13, 16, 19, 22}));  // 4
        System.out.println(aps.search(new int[]{22, 19, 16, 10, 7, 4}));      // 13
    }
}
