package com.interview.array;

/**
 * Find the smallest missing positive integer in an unsorted array.
 *
 * Move all non-positive numbers to the front, then for every positive value v in the remaining part mark
 * position v-1 (relative to the start of positives) as seen by making it negative.
 * The first unmarked position gives the answer. The input array is modified.
 *
 * Time complexity O(n)
 * Space complexity O(1)
 *
 * https://leetcode.com/problems/first-missing-positive/
 */
public class FirstPositiveMissing {
    public int firstMissingPositive(int[] nums) {
        int startOfPositive = segregate(nums);
        int positives = nums.length - startOfPositive;
        for (int i = startOfPositive; i < nums.length; i++) {
            int value = Math.abs(nums[i]);
            //compare before adding the offset so large values cannot overflow into a negative index.
            if (value <= positives) {
                int index = value + startOfPositive - 1;
                nums[index] = -Math.abs(nums[index]);
            }
        }
        for (int i = startOfPositive; i < nums.length; i++) {
            if (nums[i] > 0) {
                return i - startOfPositive + 1;
            }
        }
        return positives + 1;
    }

    private int segregate(int[] nums) {
        int start = 0;
        int end = nums.length - 1;
        while (start <= end) {
            if (nums[start] <= 0) {
                start++;
            } else if (nums[end] > 0) {
                end--;
            } else {
                swap(nums, start, end);
            }
        }
        return start;
    }

    private void swap(int[] nums, int start, int end) {
        int t = nums[start];
        nums[start] = nums[end];
        nums[end] = t;
    }

    public static void main(String[] args) {
        FirstPositiveMissing fpm = new FirstPositiveMissing();
        System.out.println(fpm.firstMissingPositive(new int[]{3, 4, -1, 1}));
        System.out.println(fpm.firstMissingPositive(new int[]{0, 0, Integer.MAX_VALUE}));
    }
}
