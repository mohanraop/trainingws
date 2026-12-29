package com.interview.string;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Find all starting indices of substrings of s that are a concatenation of every word in words exactly once
 * (all words have the same length). For every start index, greedily consume words while their counts allow.
 * <p>
 * Time complexity O(n * w * len) for n = |s|, w words of length len.
 * <p>
 * References
 * https://leetcode.com/problems/substring-with-concatenation-of-all-words/
 */
public class SubtringWithConcatentationOfWords {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> output = new ArrayList<>();
        if (s == null || words == null || words.length == 0) {
            return output;
        }
        Map<String, Integer> actual = new HashMap<>();
        Map<String, Integer> used = new HashMap<>();
        for (String word : words) {
            actual.merge(word, 1, Integer::sum);
        }
        int len = words[0].length();
        int count = words.length;
        int k = words.length * len;

        for (int i = 0; i <= s.length() - k; i++) {
            int j = i;
            int currentCount = 0;
            while (true) {
                if(j + len > s.length()) {
                    break;
                }
                String sub = s.substring(j, j + len);
                Integer actualCount = actual.get(sub);
                if (actualCount != null) {
                    int usedCount = used.getOrDefault(sub, 0);
                    if (actualCount > usedCount) {
                        j = j + len;
                        currentCount++;
                        used.put(sub, usedCount + 1);
                    } else {
                        break;
                    }
                } else {
                    break;
                }
                if (currentCount == count) {
                    break;
                }
            }
            used.clear();
            if (currentCount == count) {
                output.add(i);
            }
        }
        return output;
    }
}
