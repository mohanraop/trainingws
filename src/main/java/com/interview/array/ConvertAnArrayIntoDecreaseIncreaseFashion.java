package com.interview.array;

import java.util.Arrays;

/**
 * Convert an unsorted array into an array such that
 * a &lt;= b &gt;= c &lt;= d &gt;= e &lt;= f and so on
 *
 * {@link #convert} - quickselect the median so the smaller half is on the left, then interleave the larger
 * half into the odd positions. Expected time O(n), space O(1).
 * {@link #convert1} - sort, then swap every adjacent pair starting at index 1. Time O(n log n), space O(1).
 */
public class ConvertAnArrayIntoDecreaseIncreaseFashion {

    public void convert(int[] arr) {
        if (arr.length < 2) {
            return;
        }
        int k = (arr.length + 1) / 2;
        KthElementInArray kthElement = new KthElementInArray();
        kthElement.kthElement(arr, k);

        int high = k;
        int low = 1;
        while (low < high && high < arr.length) {
            swap(arr, low, high);
            high++;
            low += 2;
        }
    }

    /**
     * Sort the array first.
     * Then swap every adjacent element to get final result
     */
    public void convert1(int[] arr) {
        Arrays.sort(arr);
        for (int i = 1; i + 1 < arr.length; i += 2) {
            swap(arr, i, i + 1);
        }
    }

    private void swap(int[] arr, int low, int high) {
        int temp = arr[low];
        arr[low] = arr[high];
        arr[high] = temp;
    }

    public static void main(String[] args) {
        ConvertAnArrayIntoDecreaseIncreaseFashion can = new ConvertAnArrayIntoDecreaseIncreaseFashion();
        int[] arr = {0, 6, 9, 13, 10, -1, 8, 2, 4, 14, -5};
        can.convert(arr);
        System.out.println(Arrays.toString(arr));
        int[] arr1 = {0, 6, 9, 13, 10, -1, 8, 2, 4, 14, -5};
        can.convert1(arr1);
        System.out.println(Arrays.toString(arr1));
    }
}
