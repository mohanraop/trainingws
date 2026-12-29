package com.interview.misc;

import java.util.TreeMap;

/**
 * Date 03/03/2016
 * @author mohan rao
 *
 * Given an integer array nums, return the number of range sums that lie in [lower, upper] inclusive.
 *
 * Solution: a range sum nums[i..j] is prefix[j+1] - prefix[i]. For each new prefix sum p, count the earlier
 * prefix sums in [p - upper, p - lower], kept with their multiplicities in a tree map.
 *
 * Time complexity O(n log n + total size of the scanned sub-maps), which is O(n^2) in the worst case.
 * Performance can be improved to O(n log n) by using a self balancing BST which keeps the size of the subtree
 * under every node (or with merge sort).
 * Space complexity O(n)
 *
 * https://leetcode.com/problems/count-of-range-sum/
 */
public class CountRanges {

    public int countRangeSum(int[] nums, int lower, int upper) {
        if (lower > upper) {
            return 0;
        }
        TreeMap<Long, Integer> prefixCounts = new TreeMap<>();
        prefixCounts.put(0L, 1);
        long prefixSum = 0;
        int count = 0;
        for (int num : nums) {
            prefixSum += num;
            for (int c : prefixCounts.subMap(prefixSum - upper, true, prefixSum - lower, true).values()) {
                count += c;
            }
            prefixCounts.merge(prefixSum, 1, Integer::sum);
        }
        return count;
    }

    public static void main(String[] args) {
        CountRanges cr = new CountRanges();
        System.out.println(cr.countRangeSum(new int[]{0, 0}, 0, 0));      // 3
        System.out.println(cr.countRangeSum(new int[]{-2, 5, -1}, -2, 2)); // 3
    }
}
