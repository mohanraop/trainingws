package com.interview.dynamic;

/**
 * Date 03/02/2016
 * @author mohan rao
 *
 * Given n balloons, indexed from 0 to n-1. Each balloon is painted with a number on it represented
 * by array nums. You are asked to burst all the balloons. If the you burst balloon i you will
 * get nums[left] * nums[i] * nums[right] coins. Here left and right are adjacent indices of i. After the burst,
 * the left and right then becomes adjacent.
 * Find the maximum coins you can collect by bursting the balloons wisely.
 *
 * Time complexity O(n^3)
 * Space complexity O(n^2)
 *
 * Reference
 * https://leetcode.com/problems/burst-balloons/
 */
public class BurstBalloons {

    /**
     * Dynamic programming solution. T[i][j] is the max coins from bursting balloons i..j,
     * trying every k as the LAST balloon to burst in that range.
     */
    public int maxCoinsBottomUpDp(int[] nums) {
        int n = nums.length;
        if (n == 0) {
            return 0;
        }
        int[][] T = new int[n][n];

        for (int len = 1; len <= n; len++) {
            for (int i = 0; i <= n - len; i++) {
                int j = i + len - 1;
                //when k is burst last, its neighbours are the balloons just outside i..j (or 1 at the edges).
                int leftValue = i == 0 ? 1 : nums[i - 1];
                int rightValue = j == n - 1 ? 1 : nums[j + 1];
                for (int k = i; k <= j; k++) {
                    int before = k == i ? 0 : T[i][k - 1];
                    int after = k == j ? 0 : T[k + 1][j];
                    T[i][j] = Math.max(T[i][j], leftValue * nums[k] * rightValue + before + after);
                }
            }
        }
        return T[0][n - 1];
    }

    /**
     * Recursive (exponential) solution.
     */
    public int maxCoinsRec(int[] nums) {
        int[] nums1 = new int[nums.length + 2];
        nums1[0] = 1;
        nums1[nums1.length - 1] = 1;
        System.arraycopy(nums, 0, nums1, 1, nums.length);
        return maxCoinsRecUtil(nums1);
    }

    private int maxCoinsRecUtil(int[] nums) {
        if (nums.length == 2) {
            return 0;
        }

        int max = 0;
        for (int i = 1; i < nums.length - 1; i++) {
            int val = nums[i - 1] * nums[i] * nums[i + 1] + maxCoinsRecUtil(formNewArray(nums, i));
            max = Math.max(max, val);
        }
        return max;
    }

    private int[] formNewArray(int[] input, int doNotIncludeIndex) {
        int[] newArray = new int[input.length - 1];
        System.arraycopy(input, 0, newArray, 0, doNotIncludeIndex);
        System.arraycopy(input, doNotIncludeIndex + 1, newArray, doNotIncludeIndex, input.length - doNotIncludeIndex - 1);
        return newArray;
    }

    public static void main(String[] args) {
        BurstBalloons bb = new BurstBalloons();
        int[] input = {2, 4, 3, 5};
        System.out.println(bb.maxCoinsBottomUpDp(input));
        System.out.println(bb.maxCoinsRec(input));
    }
}
