package com.interview.number;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Given a list of non negative integers, arrange them such that they form the largest number.
 * For example, given [3, 30, 34, 5, 9], the largest formed number is 9534330.
 * <p>
 * Sort with a comparator that puts a before b when the concatenation ab is larger than ba. Comparing the
 * concatenations as strings (they have equal length) avoids the integer overflow of building them as numbers.
 * <p>
 * Time complexity O(n log n * d) for numbers of at most d digits.
 *
 * https://leetcode.com/problems/largest-number/
 */
public class RearrangeNumberInArrayToFormLargestNumber {

    public String largestNumber(int[] nums) {
        String[] strs = Arrays.stream(nums).mapToObj(String::valueOf).toArray(String[]::new);
        Arrays.sort(strs, new ConcatenationComparator());
        if (strs.length == 0 || strs[0].equals("0")) {
            // the largest piece is 0, so all of them are
            return "0";
        }
        return String.join("", strs);
    }

    public static void main(String[] args){
        RearrangeNumberInArrayToFormLargestNumber rni = new RearrangeNumberInArrayToFormLargestNumber();
        System.out.println(rni.largestNumber(new int[]{999999998, 999999997, 999999999}));
        System.out.println(rni.largestNumber(new int[]{3, 30, 34, 5, 9}));
        System.out.println(rni.largestNumber(new int[]{0, 9, 8}));
        System.out.println(rni.largestNumber(new int[]{0, 0}));
    }

    static class ConcatenationComparator implements Comparator<String> {
        @Override
        public int compare(String o1, String o2) {
            return (o2 + o1).compareTo(o1 + o2);
        }
    }
}
