package com.interview.string;

import java.util.HashMap;
import java.util.Map;

/**
 * Find the smallest window in s which contains all characters of t (including duplicates).
 * <p>
 * Sliding window: countMap holds, for every character of t, how many more occurrences the window still needs
 * (negative means surplus). Expand to the right until nothing is missing, then shrink from the left while the
 * window stays valid.
 * <p>
 * Time complexity O(|s| + |t|), space complexity O(|t|).
 * <p>
 * References
 * https://leetcode.com/problems/minimum-window-substring/
 * http://www.geeksforgeeks.org/find-the-smallest-window-in-a-string-containing-all-characters-of-another-string/
 */
public class SmallestWindowContaingAllCharacters {

    public String minWindow(String s, String t) {
        Map<Character, Integer> countMap = new HashMap<>();
        for (char ch : t.toCharArray()) {
            countMap.merge(ch, 1, Integer::sum);
        }
        int start = 0;
        int missing = t.length();
        int minWindow = Integer.MAX_VALUE;
        int minStart = 0;
        for (int i = 0; i < s.length(); i++) {
            Integer val = countMap.get(s.charAt(i));
            if (val == null) {
                continue;
            }
            if (val > 0) {
                missing--;
            }
            countMap.put(s.charAt(i), val - 1);
            while (missing == 0) {
                if (minWindow > i - start + 1) {
                    minWindow = i - start + 1;
                    minStart = start;
                }
                Integer startVal = countMap.get(s.charAt(start));
                if (startVal != null) {
                    if (startVal == 0) {
                        break; // removing this character would make the window invalid
                    }
                    countMap.put(s.charAt(start), startVal + 1);
                }
                start++;
            }
        }
        return minWindow != Integer.MAX_VALUE ? s.substring(minStart, minStart + minWindow) : "";
    }

    public static void main(String[] args) {
        SmallestWindowContaingAllCharacters swcac = new SmallestWindowContaingAllCharacters();
        System.out.println(swcac.minWindow("Tsuaosyogrlmnsluuorjkoruost", "soor"));
    }
}
