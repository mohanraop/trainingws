package com.interview.string;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Group anagrams together by using the sorted characters of each word as the group key.
 * Groups are returned in order of first appearance.
 * <p>
 * Time complexity O(n * k log k) for n words of length at most k, space complexity O(n * k).
 * <p>
 * https://leetcode.com/problems/anagrams/
 */
public class GroupAnagramsTogether {
    public List<List<String>> groupAnagrams(String[] strs) {
        if (strs == null || strs.length == 0) {
            return new ArrayList<>();
        }
        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String str : strs) {
            char[] chars = str.toCharArray();
            Arrays.sort(chars);
            groups.computeIfAbsent(new String(chars), key -> new ArrayList<>()).add(str);
        }
        return new ArrayList<>(groups.values());
    }
}
