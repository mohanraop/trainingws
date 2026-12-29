package com.interview.array;

import java.util.HashMap;
import java.util.Map;

/**
 * Find the length of the largest subarray with an equal number of 0s and 1s.
 *
 * Treat 0 as -1 and keep a running sum. Two equal prefix sums mean the subarray between them is balanced,
 * so remember the first index at which every prefix sum was seen (prefix sum 0 is seen at index -1).
 *
 * Time complexity O(n)
 * Space complexity O(n)
 *
 * http://www.geeksforgeeks.org/largest-subarray-with-equal-number-of-0s-and-1s/
 * Test cases
 * Starting with either 0 or 1
 * Maximum length of 0 1 2 or more
 */
public class LargestSubArrayWithEqual0sAnd1s {

    public int equalNumber(int[] arr) {
        Map<Integer, Integer> firstSeen = new HashMap<>();
        firstSeen.put(0, -1);
        int sum = 0;
        int maxLen = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i] == 0 ? -1 : 1;
            Integer first = firstSeen.putIfAbsent(sum, i);
            if (first != null) {
                maxLen = Math.max(maxLen, i - first);
            }
        }
        return maxLen;
    }

    public static void main(String[] args) {
        int[] arr = {0, 0, 0, 1, 0, 1, 0, 0, 1, 0, 0, 0};
        LargestSubArrayWithEqual0sAnd1s mse = new LargestSubArrayWithEqual0sAnd1s();
        System.out.println(mse.equalNumber(arr));
    }
}
