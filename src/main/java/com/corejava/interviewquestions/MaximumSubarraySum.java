package com.corejava.interviewquestions;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
/*
Problem Statement: Given an integer array arr, find the contiguous subarray (containing at least one number) which
has the largest sum and return its sum and print the subarray.

Examples:

Example 1:

Input: arr = [-2,1,-3,4,-1,2,1,-5,4]

Output: 6

Explanation: [4,-1,2,1] has the largest sum = 6.

Examples 2:

Input: arr = [1]

Output: 1

Explanation: Array has only one element and which is giving positive sum of 1.
 */
public class MaximumSubarraySum {

    public static void main(String[] args) {
        int[] array = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        System.out.println(maxArray(array));        // 6, prints [4, -1, 2, 1]
        System.out.println(maxArray(new int[]{1}));  // 1
        System.out.println(maxArray(new int[]{-3, -1, -2})); // -1
        System.out.println(subArray(new int[]{1, 2, 3}));
    }

    /**
     * Kadane's algorithm: the best sum ending at i is either nums[i] alone or nums[i] appended to the best sum
     * ending at i-1. O(n) time, O(1) space. Prints the winning sub-array; returns 0 for an empty array.
     */
    public static int maxArray(int[] nums) {
        if (nums.length == 0) {
            return 0;
        }
        int best = nums[0];
        int current = nums[0];
        int start = 0, bestStart = 0, bestEnd = 0;
        for (int i = 1; i < nums.length; i++) {
            if (current < 0) {
                current = nums[i];
                start = i;
            } else {
                current += nums[i];
            }
            if (current > best) {
                best = current;
                bestStart = start;
                bestEnd = i;
            }
        }
        System.out.println("max sub-array = " + Arrays.toString(Arrays.copyOfRange(nums, bestStart, bestEnd + 1)));
        return best;
    }

    /** All non-empty contiguous sub-arrays, in order of start then end index. O(n^3) output size. */
    public static List<List<Integer>> subArray(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        for (int start = 0; start < nums.length; start++) {
            List<Integer> current = new ArrayList<>();
            for (int end = start; end < nums.length; end++) {
                current.add(nums[end]);
                result.add(List.copyOf(current));
            }
        }
        return result;
    }
}
