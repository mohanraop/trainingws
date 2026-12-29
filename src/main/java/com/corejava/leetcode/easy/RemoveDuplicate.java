package com.corejava.leetcode.easy;

import java.util.Arrays;

/** LeetCode 27: remove all occurrences of {@code val} in place with a write pointer. O(n) time, O(1) space. */
public class RemoveDuplicate {
    public static void main(String[] args) {
        int[] nums = {0, 1, 2, 2, 3, 0, 4, 2};
        int val = 2;
        RemoveDuplicate duplicate = new RemoveDuplicate();
        int returnVal = duplicate.removeElement(nums, val);
        System.out.println(returnVal); // 5
        System.out.println(Arrays.toString(Arrays.copyOf(nums, returnVal))); // [0, 1, 3, 0, 4]
    }

    /** Moves every element != val to the front and returns how many there are. */
    public int removeElement(int[] nums, int val) {
        int index = 0;
        for (int num : nums) {
            if (num != val) {
                nums[index++] = num;
            }
        }
        return index;
    }
}
