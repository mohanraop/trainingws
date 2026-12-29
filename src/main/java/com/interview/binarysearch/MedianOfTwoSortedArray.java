package com.interview.binarysearch;

/**
 * Median of two sorted arrays of the same length n.
 * Compare the medians of the current ranges: the overall median lies in the upper half of the range with the
 * smaller median and the lower half of the other, so both ranges shrink by about half each step. O(log n).
 * http://www.geeksforgeeks.org/median-of-two-sorted-arrays/
 */
public class MedianOfTwoSortedArray {

    public double median(int[] arr1, int[] arr2) {
        if (arr1.length != arr2.length || arr1.length == 0) {
            throw new IllegalArgumentException("arrays must have the same non zero length");
        }
        int low1 = 0;
        int high1 = arr1.length - 1;
        int low2 = 0;
        int high2 = arr2.length - 1;
        while (true) {
            if (high1 == low1) {
                return ((double) arr1[low1] + arr2[low2]) / 2;
            }
            if (high1 - low1 == 1) {
                return ((double) Math.max(arr1[low1], arr2[low2]) + Math.min(arr1[high1], arr2[high2])) / 2;
            }
            double med1 = getMedian(arr1, low1, high1);
            double med2 = getMedian(arr2, low2, high2);
            boolean even = (high1 - low1 + 1) % 2 == 0;
            if (med1 <= med2) {
                low1 = (low1 + high1) / 2;
                high2 = (low2 + high2) / 2 + (even ? 1 : 0);
            } else {
                low2 = (low2 + high2) / 2;
                high1 = (low1 + high1) / 2 + (even ? 1 : 0);
            }
        }
    }

    private double getMedian(int[] arr, int low, int high) {
        int len = high - low + 1;
        if (len % 2 == 0) {
            return ((double) arr[low + len / 2] + arr[low + len / 2 - 1]) / 2;
        }
        return arr[low + len / 2];
    }

    public static void main(String[] args) {
        MedianOfTwoSortedArray mts = new MedianOfTwoSortedArray();
        System.out.println(mts.median(new int[]{1, 2, 3, 4, 6}, new int[]{-1, 5, 6, 7, 8})); // 4.5
        System.out.println(mts.median(new int[]{1}, new int[]{2}));                          // 1.5
    }
}
