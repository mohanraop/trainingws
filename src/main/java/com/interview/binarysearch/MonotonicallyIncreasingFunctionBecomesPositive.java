package com.interview.binarysearch;

/**
 * Find the first positive integer x at which a function (increasing once it gets positive) becomes positive.
 * Unbounded binary search: double i until f(i) > 0, then binary search (i/2, i] for the first x with
 * f(x) > 0. O(log answer).
 * http://www.geeksforgeeks.org/find-the-point-where-a-function-becomes-negative/
 */
public class MonotonicallyIncreasingFunctionBecomesPositive {

    private int f(int x) {
        return x * x - 10 * x - 20;
    }

    public int findPoint() {
        if (f(0) > 0) {
            return 0;
        }
        int i = 1;
        while (f(i) <= 0) {
            i = i * 2;
        }
        return binarySearch(i / 2, i);
    }

    /** First x in [start, end] with f(x) > 0, given f(end) > 0. */
    private int binarySearch(int start, int end) {
        while (start < end) {
            int mid = (start + end) >>> 1;
            if (f(mid) > 0) {
                end = mid;
            } else {
                start = mid + 1;
            }
        }
        return start;
    }

    public static void main(String[] args) {
        MonotonicallyIncreasingFunctionBecomesPositive mif = new MonotonicallyIncreasingFunctionBecomesPositive();
        System.out.println(mif.findPoint()); // 12
    }
}
