package com.interview.array;

import java.util.ArrayList;
import java.util.List;

/**
 * Date 10/19/2016
 * @author mohan rao
 *
 * Given a sorted integer array without duplicates, return the summary of its ranges.
 * For example, given [0,1,2,4,5,7], return ["0->2","4->5","7"].
 *
 * Solution -
 * A range ends at i when i is the last index or nums[i] + 1 != nums[i + 1]. Then add the range to the result
 * and start a new range at i + 1.
 *
 * Time complexity O(n)
 *
 * https://leetcode.com/problems/summary-ranges/
 */
public class SummaryRanges {
    public List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        int start = 0;
        for (int i = 0; i < nums.length; i++) {
            //compare as long so nums[i] == Integer.MAX_VALUE cannot overflow.
            if (i == nums.length - 1 || (long) nums[i] + 1 != nums[i + 1]) {
                result.add(makeRange(nums[start], nums[i]));
                start = i + 1;
            }
        }
        return result;
    }

    private String makeRange(int a, int b) {
        if (a == b) {
            return String.valueOf(a);
        }
        return a + "->" + b;
    }

    public static void main(String[] args) {
        SummaryRanges summaryRanges = new SummaryRanges();
        System.out.println(summaryRanges.summaryRanges(new int[]{0, 1, 2, 4, 5, 7}));
    }
}
