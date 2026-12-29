package com.interview.array;

import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;

/**
 * Finds the element that would be at (0-based) index k if the array were sorted, i.e. the (k+1)th smallest.
 * Uses quickselect (the partition step of quicksort). As a side effect the array is partitioned so that
 * everything left of index k is &lt;= arr[k] and everything right of it is &gt;= arr[k].
 *
 * A random pivot is used so sorted / reverse sorted input does not hit the O(n^2) worst case.
 *
 * Time complexity O(n) expected, O(n^2) worst case
 * Space complexity O(1)
 *
 * Test cases
 * Sorted array
 * Reverse sorted array
 */
public class KthElementInArray {

    public int kthElement(int[] arr, int k) {
        if (k < 0 || k >= arr.length) {
            throw new IllegalArgumentException("k must be in [0, " + arr.length + ") but was " + k);
        }
        int low = 0;
        int high = arr.length - 1;
        while (true) {
            int pos = quickSelect(arr, low, high);
            if (pos == k) {
                return arr[pos];
            }
            if (pos > k) {
                high = pos - 1;
            } else {
                low = pos + 1;
            }
        }
    }

    /**
     * Partitions arr[low..high] around a random pivot and returns the pivot's final index.
     */
    private int quickSelect(int[] arr, int low, int high) {
        swap(arr, low, ThreadLocalRandom.current().nextInt(low, high + 1));
        int pivot = low;
        low++;
        while (low <= high) {
            if (arr[pivot] > arr[low]) {
                low++;
                continue;
            }
            if (arr[pivot] <= arr[high]) {
                high--;
                continue;
            }
            swap(arr, low, high);
        }
        swap(arr, pivot, high);
        return high;
    }

    private void swap(int[] arr, int low, int high) {
        int temp = arr[low];
        arr[low] = arr[high];
        arr[high] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {6, 2, 1, 6, 8, 9, 6};
        KthElementInArray kthElement = new KthElementInArray();
        System.out.println(kthElement.kthElement(arr, arr.length / 2));
        System.out.println(Arrays.toString(arr));
    }
}
