package com.interview.string;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Given a list of unique words. Find all pairs of distinct indices (i, j) in the given list,
 * so that the concatenation of the two words, i.e. words[i] + words[j] is a palindrome.
 *
 * Solution -
 * First keep mapping of word and its index.
 * Then iterate through every word and split it into every possible 2 substring. Then if first substring is palindrome
 * and reverse of second substring is in map means you can form a palindrome by combing this word with the word
 * in the map.
 *
 * Time complexity is O(n*k*k) where k is the maximum word length
 *
 * Reference
 * https://leetcode.com/problems/palindrome-pairs/
 */
public class PalindromePair {

    public List<List<Integer>> palindromePairs(String[] words) {
        if (words == null || words.length < 2) {
            return new ArrayList<>();
        }
        Map<String, Integer> wordMap = new HashMap<>();
        List<List<Integer>> result = new ArrayList<>();

        for (int i = 0; i < words.length; i++) {
            wordMap.put(words[i], i);
        }

        for (int i = 0; i < words.length; i++) {
            for (int j = 0; j < words[i].length(); j++) {
                String str1 = words[i].substring(0, j + 1);
                String str2 = words[i].substring(j + 1, words[i].length());
                if (isPalindrome(str2)) {
                    Integer index = wordMap.get(reverse(str1));
                    if (index != null) {
                        createList(i, index, result);
                    }
                }
                if (isPalindrome(str1)) {
                    Integer index = wordMap.get(reverse(str2));
                    if (index != null) {
                        createList(index, i, result);
                        // an empty word pairs with a palindromic word in both orders
                        if (str2.isEmpty()) {
                            createList(i, index, result);
                        }
                    }
                }
            }
        }
        return result;
    }

    private static String reverse(String str) {
        return new StringBuilder(str).reverse().toString();
    }

    private boolean isPalindrome(String word) {
        int start = 0;
        int end = word.length() - 1;
        while (start < end) {
            if (word.charAt(start) != word.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }

    private void createList(int i1, int i2, List<List<Integer>> result) {
        if (i1 == i2) {
            return;
        }
        result.add(List.of(i1, i2));
    }

    public static void main(String[] args) {
        PalindromePair palindromePair = new PalindromePair();
        String[] words = {"bat", "tab"};
        List<List<Integer>> result = palindromePair.palindromePairs(words);
        System.out.println(result);
        String[] words1 = {"abcd", "dcba", "lls", "s", "sssll"};
        result = palindromePair.palindromePairs(words1);
        System.out.println(result);
        String[] words2 = {"", "abcd", "abba"};
        result = palindromePair.palindromePairs(words2);
        System.out.println(result);
        String[] words3 = {"a","abc","aba",""};
        result = palindromePair.palindromePairs(words3);
        System.out.println(result);
        String[] words4 = {"abcd","dcba","lls","s","sssll"};
        result = palindromePair.palindromePairs(words4);
        System.out.println(result);
    }
}
