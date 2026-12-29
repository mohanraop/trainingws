package com.interview.string;

import java.util.HashMap;
import java.util.Map;

/**
 * Date 04/03/2016
 * @author mohan rao
 *
 * Given a string, find the length of the longest substring T that contains at most k distinct characters.
 * For example, Given s = “eceba” and k = 2,
 * T is "ece" which its length is 3.
 *
 * Time complexity O(n)
 * Space complexity O(k) for the map version, O(256) for the array version
 *
 * https://leetcode.com/problems/longest-substring-with-at-most-k-distinct-characters/
 */
public class LongestSubstringWithKDistinctCharacters {
    /**
     * Sliding window with a count array. Assumes characters are in the range 0..255 (extended ASCII);
     * use {@link #lengthOfLongestSubstringKDistinctUsingMap(String, int)} for arbitrary characters.
     */
    public int lengthOfLongestSubstringKDistinct(String s, int k) {
        if (k <= 0 || s.isEmpty()) {
            return 0;
        }
        int[] ascii = new int[256];
        int count = 0;
        int start = 0;
        int max = 0;
        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i);
            if (count < k) {
                if (ascii[ch] == 0) {
                    count++;
                }
            } else if (ascii[ch] == 0){
                while (start < i) {
                    char ch1 = s.charAt(start++);
                    ascii[ch1]--;
                    if (ascii[ch1] == 0) {
                        break;
                    }
                }
            }
            ascii[ch]++;
            max = Math.max(max, i - start + 1);
        }
        return max;
    }

    /**
     * Same sliding window, but works for any character set.
     */
    public int lengthOfLongestSubstringKDistinctUsingMap(String s, int k) {
        if (k <= 0 || s.isEmpty()) {
            return 0;
        }
        Map<Character, Integer> countMap = new HashMap<>();
        int max = 0;
        int start = 0;
        for (int i = 0; i < s.length(); i++) {
            countMap.merge(s.charAt(i), 1, Integer::sum);
            // shrink from the left until at most k distinct characters remain
            while (countMap.size() > k) {
                countMap.computeIfPresent(s.charAt(start++), (key, val) -> val == 1 ? null : val - 1);
            }
            max = Math.max(max, i - start + 1);
        }
        return max;
    }
}
