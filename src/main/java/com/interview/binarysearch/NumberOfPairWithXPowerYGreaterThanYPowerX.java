package com.interview.binarysearch;

import java.util.Arrays;

/**
 * Count pairs (x from X, y from Y) with x^y > y^x, for non negative integers.
 * For x > 1 the rule is "y > x" (found by binary search in sorted Y) with these exceptions:
 * y = 0 and y = 1 always count; for x = 2, y = 3 and y = 4 do not count (2^3 < 3^2, 2^4 == 4^2);
 * for x = 3, y = 2 counts (3^2 > 2^3). x = 0 never counts, x = 1 counts only with y = 0.
 * O((m + n) log n).
 * http://www.geeksforgeeks.org/find-number-pairs-xy-yx/
 */
public class NumberOfPairWithXPowerYGreaterThanYPowerX {

    public int countPairs(int[] X, int[] Y) {
        // counts of the small y values that need special handling
        int[] smallCount = new int[5];
        for (int y : Y) {
            if (y < smallCount.length) {
                smallCount[y]++;
            }
        }
        int[] sortedY = Y.clone();
        Arrays.sort(sortedY);
        int countPairs = 0;
        for (int x : X) {
            countPairs += count(x, sortedY, smallCount);
        }
        return countPairs;
    }

    private int count(int x, int[] Y, int[] smallCount) {
        if (x == 0) {
            return 0;
        }
        if (x == 1) {
            return smallCount[0];
        }
        int result = Y.length - upperBound(x, Y);
        result += smallCount[0] + smallCount[1];
        if (x == 2) {
            result -= smallCount[3] + smallCount[4];
        }
        if (x == 3) {
            result += smallCount[2];
        }
        return result;
    }

    /** Index of the first element greater than x, or arr.length if there is none. */
    private int upperBound(int x, int[] arr) {
        int low = 0;
        int high = arr.length;
        while (low < high) {
            int mid = (low + high) >>> 1;
            if (arr[mid] > x) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }
        return low;
    }

    public static void main(String[] args) {
        NumberOfPairWithXPowerYGreaterThanYPowerX nop = new NumberOfPairWithXPowerYGreaterThanYPowerX();
        int[] X = {7, 9, 5, 8, 9, 11, 0, 1, 1, 3};
        int[] Y = {6, 8, 9, 11, 14, 5, 1, 0, 2, 3, 9};
        System.out.println(nop.countPairs(X, Y));
        System.out.println(nop.countPairs(new int[]{2, 20}, new int[]{1, 1, 4, 14})); // x=2: 1,1,14 ; x=20: 1,1 -> 5
    }
}
