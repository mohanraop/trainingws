package com.interview.dynamic;

import java.util.Arrays;

/**
 * Longest bitonic subsequence: a subsequence that first strictly increases and then strictly decreases.
 * <p>
 * For every index compute the longest increasing subsequence ending there (lis) and the longest
 * decreasing subsequence starting there (lds); the answer is max(lis[i] + lds[i] - 1).
 * <p>
 * Time complexity O(n^2), space complexity O(n).
 * <p>
 * http://www.geeksforgeeks.org/dynamic-programming-set-15-longest-bitonic-subsequence/
 */
public class BitonicSequence {

    public int longestSequence(int[] arr) {
        int n = arr.length;
        int[] lis = new int[n];
        int[] lds = new int[n];
        Arrays.fill(lis, 1);
        Arrays.fill(lds, 1);

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (arr[i] > arr[j]) {
                    lis[i] = Math.max(lis[i], lis[j] + 1);
                }
            }
        }

        for (int i = n - 2; i >= 0; i--) {
            for (int j = n - 1; j > i; j--) {
                if (arr[i] > arr[j]) {
                    lds[i] = Math.max(lds[i], lds[j] + 1);
                }
            }
        }

        int max = 0;
        for (int i = 0; i < n; i++) {
            max = Math.max(max, lis[i] + lds[i] - 1);
        }
        return max;
    }

    public static void main(String[] args) {
        BitonicSequence bs = new BitonicSequence();
        int[] arr = {1, 4, 3, 7, 2, 1, 8, 11, 13, 0};
        System.out.println(bs.longestSequence(arr));
    }
}
