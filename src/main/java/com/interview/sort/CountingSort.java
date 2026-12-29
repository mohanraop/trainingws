package com.interview.sort;

import java.util.Arrays;

/**
 * Counting sort for integers in a small range [min, max]: count occurrences, then write values back.
 * {@link #sort} rewrites values directly; {@link #sort1} uses prefix sums to place each element and is stable.
 * O(n + k) time and O(n + k) space, where k = max - min + 1.
 */
public class CountingSort {

    public void sort(int[] arr) {
        if (arr.length == 0) {
            return;
        }
        int min = Arrays.stream(arr).min().getAsInt();
        int[] count = new int[range(arr, min)];
        for (int a : arr) {
            count[a - min]++;
        }
        int c = 0;
        for (int i = 0; i < count.length; i++) {
            while (count[i]-- > 0) {
                arr[c++] = i + min;
            }
        }
    }

    public void sort1(int[] arr) {
        if (arr.length == 0) {
            return;
        }
        int min = Arrays.stream(arr).min().getAsInt();
        int[] count = new int[range(arr, min)];
        int[] output = new int[arr.length];
        for (int a : arr) {
            count[a - min]++;
        }
        // count[v] becomes the number of elements <= v, i.e. one past v's last output slot
        for (int i = 1; i < count.length; i++) {
            count[i] += count[i - 1];
        }
        // walk backwards so equal elements keep their relative order (stability)
        for (int i = arr.length - 1; i >= 0; i--) {
            output[--count[arr[i] - min]] = arr[i];
        }
        System.arraycopy(output, 0, arr, 0, arr.length);
    }

    private static int range(int[] arr, int min) {
        long k = (long) Arrays.stream(arr).max().getAsInt() - min + 1;
        if (k > 100_000_000) {
            throw new IllegalArgumentException("value range too large for counting sort: " + k);
        }
        return (int) k;
    }

    public static void main(String[] args) {
        int[] arr = {6, 1, 6, 7, 3, 1};
        CountingSort cs = new CountingSort();
        cs.sort1(arr);
        System.out.println(Arrays.toString(arr)); // [1, 1, 3, 6, 6, 7]
        int[] withNegatives = {4, -2, 15, 0, -2};
        cs.sort(withNegatives);
        System.out.println(Arrays.toString(withNegatives)); // [-2, -2, 0, 4, 15]
    }
}
