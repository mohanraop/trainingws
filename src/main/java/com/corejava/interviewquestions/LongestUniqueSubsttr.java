package com.corejava.interviewquestions;

import java.util.HashMap;
import java.util.Map;

/**
 * Length of the longest substring without repeating characters, with a sliding window that jumps its left edge
 * past the previous occurrence of a repeated character. O(n) time, O(alphabet) space.
 */
public class LongestUniqueSubsttr {

    public static int findlongest(String str) {
        if (str == null || str.isEmpty()) {
            return 0;
        }
        Map<Character, Integer> lastSeen = new HashMap<>();
        int maxLength = 0;
        int windowStart = 0;
        for (int i = 0; i < str.length(); i++) {
            Integer prev = lastSeen.put(str.charAt(i), i);
            if (prev != null && prev >= windowStart) {
                windowStart = prev + 1;
            }
            maxLength = Math.max(maxLength, i - windowStart + 1);
        }
        return maxLength;
    }

    public static void main(String[] args) {
        // expected: 7, 6, 3, 1, 3, 3, 0, 1
        for (String str : new String[]{"geeksforgeeks", "ABDEFGABEF", "abcabcbb", "bbbbb", "pwwkew", "dvdf", "", " "}) {
            System.out.println("The length of the longest non-repeating character substring of \""
                    + str + "\" is " + findlongest(str));
        }
    }
}
