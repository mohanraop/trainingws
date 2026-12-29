package com.corejava.leetcode.easy;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;


/** LeetCode 169: element occurring more than n/2 times. Counting map O(n) space, and Boyer-Moore voting O(1) space. */
public class MajorityElementInArray {
    public static void main(String[] args) {
        int[] nums = {2, 2, 1, 1, 1, 2, 2};
        MajorityElementInArray mea = new MajorityElementInArray();
        System.out.println(mea.majorityElement(nums));           // 2
        System.out.println(mea.majorityElementBoyerMoore(nums)); // 2
    }

    /** Counts every value. O(n) time, O(n) space. Returns 0 if there is no majority element. */
    public int majorityElement(int[] nums) {
        int threshold = nums.length / 2;
        return Arrays.stream(nums)
                .boxed()
                .collect(Collectors.toMap(num -> num, num -> 1, Integer::sum))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() > threshold)
                .map(Map.Entry::getKey)
                .findFirst()
                .orElse(0);
    }

    /**
     * Boyer-Moore voting: pairs off different values; a majority element survives the cancellation.
     * O(n) time, O(1) space (the follow-up). Assumes a majority element exists, as the problem guarantees.
     */
    public int majorityElementBoyerMoore(int[] nums) {
        int candidate = 0;
        int count = 0;
        for (int num : nums) {
            if (count == 0) {
                candidate = num;
            }
            count += num == candidate ? 1 : -1;
        }
        return candidate;
    }
}
/*
Given an array nums of size n, return the majority element.

The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume that the majority element always exists in the array.



Example 1:

Input: nums = [3,2,3]
Output: 3
Example 2:

Input: nums = [2,2,1,1,1,2,2]
Output: 2


Constraints:

n == nums.length
1 <= n <= 5 * 10^4
-10^9 <= nums[i] <= 10^9


Follow-up: Could you solve the problem in linear time and in O(1) space?
 */