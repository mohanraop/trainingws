package com.interview.array;

/**
 * Result of a maximum subarray search: the subarray runs from {@code start} to {@code end} (inclusive, possibly
 * wrapping around the end of the array) and has the given {@code sum}.
 */
record Triplet(int start, int end, int sum) {
}

/**
 * Maximum contiguous sum in a circular array.
 *
 * The answer is either a normal (non wrapping) maximum subarray found by Kadane's algorithm, or a wrapping one.
 * A wrapping subarray is everything except some middle part, so its best sum is total - (minimum subarray sum).
 * The minimum subarray is found with Kadane's algorithm as well. The input array is not modified.
 *
 * Time complexity O(n)
 * Space complexity O(1)
 *
 * http://www.geeksforgeeks.org/maximum-contiguous-circular-sum/
 * Test cases
 * All negative
 * All positives
 * all 0s
 */
public class KadaneWrapArray {

    public Triplet kadaneWrap(int[] arr) {
        Triplet straightKadane = kadane(arr);
        //if every element is negative the best answer is the single largest element; wrapping cannot help.
        if (straightKadane.sum() < 0) {
            return straightKadane;
        }
        int total = 0;
        for (int value : arr) {
            total += value;
        }
        Triplet minimum = minKadane(arr);
        int wrappedSum = total - minimum.sum();
        boolean minimumCoversWholeArray = minimum.start() == 0 && minimum.end() == arr.length - 1;
        if (!minimumCoversWholeArray && straightKadane.sum() < wrappedSum) {
            int n = arr.length;
            return new Triplet((minimum.end() + 1) % n, (minimum.start() - 1 + n) % n, wrappedSum);
        }
        return straightKadane;
    }

    /**
     * Classic Kadane's algorithm for the maximum (non wrapping) subarray. Works for all-negative input too,
     * in which case the single largest element is returned.
     */
    public Triplet kadane(int[] arr) {
        if (arr.length == 0) {
            throw new IllegalArgumentException("array must not be empty");
        }
        int current = 0;
        int currentStart = 0;
        int maxSum = Integer.MIN_VALUE;
        int maxStart = 0;
        int maxEnd = 0;
        for (int i = 0; i < arr.length; i++) {
            if (current <= 0) {
                current = arr[i];
                currentStart = i;
            } else {
                current += arr[i];
            }
            if (current > maxSum) {
                maxSum = current;
                maxStart = currentStart;
                maxEnd = i;
            }
        }
        return new Triplet(maxStart, maxEnd, maxSum);
    }

    /**
     * Kadane's algorithm for the minimum (non wrapping) subarray.
     */
    private Triplet minKadane(int[] arr) {
        int current = 0;
        int currentStart = 0;
        int minSum = Integer.MAX_VALUE;
        int minStart = 0;
        int minEnd = 0;
        for (int i = 0; i < arr.length; i++) {
            if (current >= 0) {
                current = arr[i];
                currentStart = i;
            } else {
                current += arr[i];
            }
            if (current < minSum) {
                minSum = current;
                minStart = currentStart;
                minEnd = i;
            }
        }
        return new Triplet(minStart, minEnd, minSum);
    }

    public static void main(String[] args) {
        KadaneWrapArray kwa = new KadaneWrapArray();
        System.out.println(kwa.kadaneWrap(new int[]{12, -2, -6, 5, 9, -7, 3}));
        System.out.println(kwa.kadaneWrap(new int[]{8, -8, 9, -9, 10, -11, 12}));
        System.out.println(kwa.kadaneWrap(new int[]{-3, -1, -2}));
    }
}
