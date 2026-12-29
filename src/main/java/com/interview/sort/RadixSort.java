package com.interview.sort;

import java.util.Arrays;

/**
 * LSD radix sort for non-negative integers: a stable counting sort on each decimal digit, least significant first.
 * O(d * (n + 10)) time for d digits, O(n) extra space.
 */
public class RadixSort {

    private void countSort(int[] arr, long exp) {
        int[] count = new int[10];
        int[] output = new int[arr.length];
        for (int a : arr) {
            count[digit(a, exp)]++;
        }
        for (int i = 1; i < count.length; i++) {
            count[i] += count[i - 1];
        }
        // backwards keeps it stable, which LSD radix sort relies on
        for (int i = arr.length - 1; i >= 0; i--) {
            output[--count[digit(arr[i], exp)]] = arr[i];
        }
        System.arraycopy(output, 0, arr, 0, arr.length);
    }

    private static int digit(int value, long exp) {
        return (int) ((value / exp) % 10);
    }

    public void radixSort(int[] arr) {
        if (arr.length == 0) {
            return;
        }
        int max = Arrays.stream(arr).max().getAsInt();
        if (Arrays.stream(arr).anyMatch(a -> a < 0)) {
            throw new IllegalArgumentException("radix sort here supports non-negative values only");
        }
        // long exponent: exp *= 10 on an int overflows once max has 10 digits
        for (long exp = 1; max / exp > 0; exp *= 10) {
            countSort(arr, exp);
        }
    }

    public static void main(String[] args) {
        int[] arr = {101, 10, 11, 66, 94, 26, 125};
        RadixSort rs = new RadixSort();
        rs.radixSort(arr);
        System.out.println(Arrays.toString(arr));
        int[] big = {2_000_000_000, 5, Integer.MAX_VALUE, 1_500_000_000};
        rs.radixSort(big);
        System.out.println(Arrays.toString(big));
    }
}
