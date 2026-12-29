package com.interview.string;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Print all anagrams together. Builds an inverted index from the sorted characters of each word to the
 * positions of the words having them, then prints each group.
 * <p>
 * Time complexity O(n * k log k) for n words of length at most k.
 */
public class PrintAnagramTogether {

    public void print(String[] string) {
        Map<String, List<Integer>> invertedIndex = new LinkedHashMap<>();
        for (int index = 0; index < string.length; index++) {
            char[] charArray = string[index].toCharArray();
            Arrays.sort(charArray);
            invertedIndex.computeIfAbsent(new String(charArray), key -> new ArrayList<>()).add(index);
        }
        for (List<Integer> positions : invertedIndex.values()) {
            for (int i : positions) {
                System.out.println(string[i]);
            }
        }
    }

    public static void main(String[] args) {
        String[] str = {"cat", "dog", "tac", "god", "act"};
        new PrintAnagramTogether().print(str);
    }
}
