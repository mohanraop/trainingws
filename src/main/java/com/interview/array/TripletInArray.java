package com.interview.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Find a triplet that sums to a given value, and (3Sum) all unique triplets that sum to zero.
 *
 * Sort, fix the first element and find the remaining pair with two pointers moving towards each other.
 *
 * Time complexity O(n^2)
 * Space complexity O(1) besides the output (the input is sorted in place)
 *
 * http://www.geeksforgeeks.org/find-a-triplet-that-sum-to-a-given-value/
 */
public class TripletInArray {

    record Triplet(int a, int b, int c) {
        @Override
        public String toString() {
            return a + " " + b + " " + c;
        }
    }

    /**
     * @return a triplet summing to {@code sum}, or null if there is none.
     */
    public Triplet findTriplet(int[] input, int sum) {
        Arrays.sort(input);
        for (int i = 0; i < input.length - 2; i++) {
            int start = i + 1;
            int end = input.length - 1;
            long remaining = (long) sum - input[i];
            while (start < end) {
                long pairSum = (long) input[start] + input[end];
                if (pairSum == remaining) {
                    return new Triplet(input[i], input[start], input[end]);
                }
                if (pairSum < remaining) {
                    start++;
                } else {
                    end--;
                }
            }
        }
        return null;
    }

    /**
     * https://leetcode.com/problems/3sum/
     */
    public List<List<Integer>> threeSum(int[] nums) {
        Arrays.sort(nums);
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < nums.length - 2; i++) {
            if (i != 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            int start = i + 1;
            int end = nums.length - 1;
            while (start < end) {
                long total = (long) nums[i] + nums[start] + nums[end];
                if (total == 0) {
                    result.add(List.of(nums[i], nums[start], nums[end]));
                    start++;
                    end--;
                    while (start < end && nums[start] == nums[start - 1]) {
                        start++;
                    }
                    while (start < end && nums[end] == nums[end + 1]) {
                        end--;
                    }
                } else if (total < 0) {
                    start++;
                } else {
                    end--;
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        TripletInArray tip = new TripletInArray();
        int[] input = {1, 2, 6, 9, 11, 18, 26, 28};
        System.out.println(tip.findTriplet(input, 22));
        System.out.println(tip.threeSum(new int[]{-1, 0, 1, 2, -1, -4}));
    }
}
