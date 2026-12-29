package com.corejava.interviewquestions;

import java.util.Arrays;

/** Length of the longest strictly increasing subsequence, bottom-up DP and top-down memoisation. Both O(n^2). */
class LongestIncreasingSubsequence {

    /** lis[i] = length of the LIS ending at arr[i]. O(n^2) time, O(n) space. */
    static int lis1(int[] arr, int n) {
        int[] lis = new int[n];
        int max = 0;
        for (int i = 0; i < n; i++) {
            lis[i] = 1;
            for (int j = 0; j < i; j++) {
                if (arr[i] > arr[j] && lis[i] < lis[j] + 1) {
                    lis[i] = lis[j] + 1;
                }
            }
            max = Math.max(max, lis[i]);
        }
        return max;
    }

    /**
     * Longest increasing subsequence of a[idx..] whose elements are all greater than a[prevIdx]
     * (no lower bound when prevIdx == -1). dp is indexed by prevIdx + 1.
     */
    static int f(int idx, int prevIdx, int n, int[] a, int[][] dp) {
        if (idx == n) {
            return 0;
        }
        if (dp[idx][prevIdx + 1] != -1) {
            return dp[idx][prevIdx + 1];
        }
        int best = f(idx + 1, prevIdx, n, a, dp); // skip a[idx]
        if (prevIdx == -1 || a[idx] > a[prevIdx]) {
            best = Math.max(best, 1 + f(idx + 1, idx, n, a, dp)); // take a[idx]
        }
        return dp[idx][prevIdx + 1] = best;
    }

    /** Memoised recursion: O(n^2) time and space, O(n) recursion depth. */
    static int lis2(int[] arr, int n) {
        int[][] dp = new int[n + 1][n + 1];
        for (int[] row : dp) {
            Arrays.fill(row, -1);
        }
        return f(0, -1, n, arr, dp);
    }

    public static void main(String[] args) {
        int[] arr = {10, 22, 9, 33, 21, 50, 41, 60};
        System.out.println("Length of lis (bottom-up) is " + lis1(arr, arr.length)); // 5
        System.out.println("Length of lis (memoised) is " + lis2(arr, arr.length));  // 5
    }
}
