package com.interview.recursion;

import java.util.HashMap;
import java.util.Map;

/**
 * Date 05/09/2017
 * @author mohan rao
 *
 * Given positive integers, add parentheses to a / b / c / ... so that the value is maximized and return the
 * expression as a string without redundant parentheses.
 *
 * Recursion over intervals: the max of nums[start..end] is max(left) / min(right) over every split point, and
 * the min is min(left) / max(right). Results per (start, end, maximize) are memoized.
 * Time complexity O(n^3), space complexity O(n^2).
 *
 * https://leetcode.com/problems/optimal-division/#/description
 */
public class OptimalDivision {

    private record Result(double val, String str) {
    }

    public String optimalDivision(int[] nums) {
        if (nums == null || nums.length == 0) {
            return "";
        }
        return optimalDivision(nums, 0, nums.length - 1, true, new HashMap<>()).str();
    }

    private Result optimalDivision(int[] nums, int start, int end, boolean maximize, Map<String, Result> memo) {
        if (start == end) {
            return new Result(nums[start], String.valueOf(nums[start]));
        }
        String key = start + ":" + end + ":" + maximize;
        Result cached = memo.get(key);
        if (cached != null) {
            return cached;
        }

        Result best = null;
        for (int i = start; i < end; i++) {
            Result d1 = optimalDivision(nums, start, i, maximize, memo);
            Result d2 = optimalDivision(nums, i + 1, end, !maximize, memo);
            double val = d1.val() / d2.val();
            if (best == null || (maximize ? val > best.val() : val < best.val())) {
                // division is left associative, so only a right operand with more than one number needs parentheses
                String str = i + 1 < end ? d1.str() + "/(" + d2.str() + ")" : d1.str() + "/" + d2.str();
                best = new Result(val, str);
            }
        }
        memo.put(key, best);
        return best;
    }

    public static void main(String[] args) {
        OptimalDivision od = new OptimalDivision();
        System.out.println(od.optimalDivision(new int[]{1000, 100, 10, 2}));
        System.out.println(od.optimalDivision(new int[]{6, 2, 3, 4, 5}));
    }
}
