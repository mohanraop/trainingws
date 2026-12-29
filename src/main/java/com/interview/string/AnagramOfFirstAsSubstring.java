package com.interview.string;

import java.util.HashMap;
import java.util.Map;

/**
 * Given two strings, tell whether some anagram (permutation) of the first one is a substring of the second.
 * <p>
 * Solution: slide a window of size {@code str1.length} over {@code str2}, keeping per-character counts of
 * the window and tracking how many distinct characters currently have exactly the required count. When every
 * required character matches, the window is an anagram of {@code str1}.
 * <p>
 * Time complexity O(n + m), space complexity O(alphabet).
 * <p>
 * http://www.careercup.com/question?id=5389078581215232
 */
public class AnagramOfFirstAsSubstring {

    public boolean isSubString(char[] str1, char[] str2) {
        int m = str1.length;
        if (m == 0) {
            return true;
        }
        if (m > str2.length) {
            return false;
        }
        Map<Character, Integer> need = new HashMap<>();
        for (char ch : str1) {
            need.merge(ch, 1, Integer::sum);
        }
        Map<Character, Integer> window = new HashMap<>();
        int matched = 0; // number of distinct characters whose window count equals the needed count
        for (int i = 0; i < str2.length; i++) {
            matched += add(str2[i], 1, window, need);
            if (i >= m) {
                matched += add(str2[i - m], -1, window, need);
            }
            if (matched == need.size()) {
                return true;
            }
        }
        return false;
    }

    /**
     * Adjusts the window count of {@code ch} by {@code delta} and returns the change in the number of matched characters.
     */
    private int add(char ch, int delta, Map<Character, Integer> window, Map<Character, Integer> need) {
        Integer required = need.get(ch);
        if (required == null) {
            return 0;
        }
        int before = window.getOrDefault(ch, 0);
        int after = before + delta;
        window.put(ch, after);
        if (after == required) {
            return 1;
        }
        return before == required ? -1 : 0;
    }

    public static void main(String[] args) {
        AnagramOfFirstAsSubstring ana = new AnagramOfFirstAsSubstring();
        System.out.println(ana.isSubString("aaabccde".toCharArray(), "tbcdaacaaecbd".toCharArray())); // true
        System.out.println(ana.isSubString("ab".toCharArray(), "aac".toCharArray()));                 // false
    }
}
