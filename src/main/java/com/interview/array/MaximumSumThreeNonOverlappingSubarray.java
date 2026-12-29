package com.interview.array;

import java.util.Arrays;

/**
 * Find three non-overlapping subarrays of length k with maximum total sum and return their starting indices.
 * If there are multiple answers, return the lexicographically smallest one.
 *
 * windowSum[j] is the sum of the window starting at j. dp[i][j] is the best total of i windows whose starts are
 * all &gt;= j (or "impossible" if they do not fit). Building the table from the right lets the answer be rebuilt
 * from the left, preferring the earliest start on ties, which gives the lexicographically smallest indices.
 *
 * Time complexity O(n)
 * Space complexity O(n)
 *
 * https://leetcode.com/problems/maximum-sum-of-3-non-overlapping-subarrays/description/
 */
public class MaximumSumThreeNonOverlappingSubarray {

    private static final int WINDOWS = 3;
    private static final long IMPOSSIBLE = Long.MIN_VALUE / 4;

    public int[] maxSumOfThreeSubarrays(int[] nums, int k) {
        if (k <= 0 || nums.length < WINDOWS * k) {
            throw new IllegalArgumentException("need k > 0 and at least 3k elements");
        }
        int windows = nums.length - k + 1;
        long[] windowSum = new long[windows];
        long sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            if (i >= k) {
                sum -= nums[i - k];
            }
            if (i >= k - 1) {
                windowSum[i - k + 1] = sum;
            }
        }

        //dp[i][j] for j in [0, windows]; index windows (and beyond, via j + k) means no window starts left.
        long[][] dp = new long[WINDOWS + 1][windows + k + 1];
        for (int i = 1; i <= WINDOWS; i++) {
            Arrays.fill(dp[i], IMPOSSIBLE);
            for (int j = windows - 1; j >= 0; j--) {
                long take = dp[i - 1][j + k] == IMPOSSIBLE ? IMPOSSIBLE : windowSum[j] + dp[i - 1][j + k];
                dp[i][j] = Math.max(dp[i][j + 1], take);
            }
        }

        int[] output = new int[WINDOWS];
        int j = 0;
        for (int i = WINDOWS; i > 0; j++) {
            //take the window at j whenever doing so still achieves the optimum: earliest start wins ties.
            if (dp[i - 1][j + k] != IMPOSSIBLE && windowSum[j] + dp[i - 1][j + k] == dp[i][j]) {
                output[WINDOWS - i] = j;
                i--;
                j += k - 1;
            }
        }
        return output;
    }

    public static void main(String[] args) {
        MaximumSumThreeNonOverlappingSubarray mss = new MaximumSumThreeNonOverlappingSubarray();
        int[] input1 = {1, 2, 1, 2, 6, 7, 5, 1};
        System.out.println(Arrays.toString(mss.maxSumOfThreeSubarrays(input1, 2)));
    }
}
