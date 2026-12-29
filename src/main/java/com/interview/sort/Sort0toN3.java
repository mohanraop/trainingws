package com.interview.sort;

import java.util.Arrays;

/**
 * http://www.geeksforgeeks.org/sort-n-numbers-range-0-n2-1-linear-time/
 * Sorts n numbers in the range [0, n^3 - 1] in linear time: radix sort with base n, so every value has at most
 * three base-n digits and three stable counting-sort passes suffice. O(n) time and space.
 */
public class Sort0toN3 {

    public void sort(int[] arr, int n) {
        if (n <= 1) {
            return;
        }
        long limit = (long) n * n * n;
        for (int a : arr) {
            if (a < 0 || a >= limit) {
                throw new IllegalArgumentException(a + " is outside [0, n^3 - 1]");
            }
        }
        sort(arr, n, 1);
        sort(arr, n, n);
        sort(arr, n, (long) n * n);
    }

    private void sort(int[] arr, int n, long exp) {
        int[] count = new int[n];
        for (int a : arr) {
            count[(int) ((a / exp) % n)]++;
        }
        for (int i = 1; i < n; i++) {
            count[i] += count[i - 1];
        }
        int[] output = new int[arr.length];
        for (int i = arr.length - 1; i >= 0; i--) {
            output[--count[(int) ((arr[i] / exp) % n)]] = arr[i];
        }
        System.arraycopy(output, 0, arr, 0, arr.length);
    }

    public static void main(String[] args) {
        int[] arr = {100, 2, 124, 18, 36};
        Sort0toN3 sn = new Sort0toN3();
        sn.sort(arr, arr.length);
        System.out.println(Arrays.toString(arr));
    }
}
