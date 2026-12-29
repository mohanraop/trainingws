package com.interview.misc;

import java.util.TreeSet;

/**
 * Date 10/26/2016
 * @author mohan rao
 *
 * Given an array of integers,
 * find out whether there are two distinct indices i and j in the array such that the difference
 * between nums[i] and nums[j] is at most t and the difference between i and j is at most k.
 *
 * Solution
 * Keep a sorted set (tree) of the last k numbers. For every new number check if the set has a number in
 * [num - t, num + t] using ceiling(). If yes return true, otherwise add the number and drop nums[i - k] so the
 * window stays at k numbers. Values are widened to long so num - t and num + t cannot overflow. All values in
 * the window are distinct, since a duplicate (difference 0 <= t) would already have returned true.
 *
 * Time complexity O(nlogk)
 * Space complexity O(k)
 *
 * https://leetcode.com/problems/contains-duplicate-iii/
 */
public class ContainsNumberWithinKDistance {

    public boolean containsNearbyAlmostDuplicate(int[] nums, int k, int t) {
        if (nums.length < 2 || k <= 0 || t < 0) {
            return false;
        }
        TreeSet<Long> window = new TreeSet<>();
        for (int i = 0; i < nums.length; i++) {
            long num = nums[i];
            Long candidate = window.ceiling(num - t);
            if (candidate != null && candidate <= num + t) {
                return true;
            }
            window.add(num);
            if (i >= k) {
                window.remove((long) nums[i - k]);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        ContainsNumberWithinKDistance c = new ContainsNumberWithinKDistance();
        System.out.println(c.containsNearbyAlmostDuplicate(new int[]{1, 5, 9, 1, 5, 9}, 2, 3));                    // false
        System.out.println(c.containsNearbyAlmostDuplicate(new int[]{1, 2, 3, 1}, 3, 0));                          // true
        System.out.println(c.containsNearbyAlmostDuplicate(new int[]{-1, Integer.MAX_VALUE}, 1, Integer.MAX_VALUE)); // false
    }
}
