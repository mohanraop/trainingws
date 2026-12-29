package com.interview.dynamic;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Date 08/01/2014
 * @author tusrao
 *
 * Given a string and a dictionary, split this string into multiple words such that
 * each word belongs in dictionary.
 *
 * e.g peanutbutter -> pea nut butter
 * e.g Iliketoplay -> I like to play
 *
 * Solution
 * DP solution to this problem
 * if( input[i...j] belongs in dictionary) T[i][j] = i
 * else{
 *     T[i][j] = k if T[i][k-1] != -1 && T[k][j] != -1
 *
 * The interval DP is O(n^3) time (plus substring cost) and O(n^2) space.
 * The memoized top down versions are O(n * maxWordLength) states.
 *
 * Test cases
 * 1) Empty string
 * 2) String where entire string is in dictionary
 * 3) String which cannot be split into words which are in dictionary
 * 4) String which can be split into words which are in dictionary
 */
public class BreakMultipleWordsWithNoSpaceIntoSpace {

    /**
     * Recursive and slow version of breaking word problem.
     * If no words can be formed it returns null
     */
    public String breakWord(char[] str, int low, Set<String> dictionary) {
        StringBuilder buff = new StringBuilder();
        for (int i = low; i < str.length; i++) {
            buff.append(str[i]);
            String prefix = buff.toString();
            if (dictionary.contains(prefix)) {
                String result = breakWord(str, i + 1, dictionary);
                if (result != null) {
                    return prefix + " " + result;
                }
            }
        }
        String remaining = buff.toString();
        return dictionary.contains(remaining) ? remaining : null;
    }

    /**
     * Dynamic programming version for breaking word problem.
     * It returns null string if string cannot be broken into multipe words
     * such that each word is in dictionary.
     * Gives preference to longer words over splits
     * e.g peanutbutter with dict{pea nut butter peanut} it would result in
     * peanut butter instead of pea nut butter.
     */
    public String breakWordDP(String word, Set<String> dict) {
        int n = word.length();
        if (n == 0) {
            return "";
        }
        int[][] T = new int[n][n];
        for (int[] row : T) {
            Arrays.fill(row, -1); //-1 indicates string between i to j cannot be split
        }

        //fill up the matrix in bottom up manner
        for (int l = 1; l <= n; l++) {
            for (int i = 0; i < n - l + 1; i++) {
                int j = i + l - 1;
                //if string between i to j is in dictionary T[i][j] is true
                if (dict.contains(word.substring(i, j + 1))) {
                    T[i][j] = i;
                    continue;
                }
                //find a k between i+1 to j such that T[i][k-1] && T[k][j] are both true.
                //Picking the smallest such k guarantees word[i..k-1] is itself a dictionary word.
                for (int k = i + 1; k <= j; k++) {
                    if (T[i][k - 1] != -1 && T[k][j] != -1) {
                        T[i][j] = k;
                        break;
                    }
                }
            }
        }
        if (T[0][n - 1] == -1) {
            return null;
        }

        //create space separated words from string
        StringBuilder buffer = new StringBuilder();
        int i = 0;
        int j = n - 1;
        while (true) {
            int k = T[i][j];
            if (i == k) {
                buffer.append(word, i, j + 1);
                break;
            }
            buffer.append(word, i, k).append(' ');
            i = k;
        }

        return buffer.toString();
    }

    /**
     * Prints all the words possible instead of just one combination.
     * Reference
     * https://leetcode.com/problems/word-break-ii/
     */
    public List<String> wordBreakTopDown(String s, Set<String> wordDict) {
        Map<Integer, List<String>> dp = new HashMap<>();
        return wordBreakUtil(s, wordDict, dp, 0, maxWordLength(wordDict));
    }

    private List<String> wordBreakUtil(String s, Set<String> dict, Map<Integer, List<String>> dp, int start, int max) {
        if (start == s.length()) {
            return Collections.singletonList("");
        }

        List<String> cached = dp.get(start);
        if (cached != null) {
            return cached;
        }

        List<String> words = new ArrayList<>();
        for (int i = start; i < start + max && i < s.length(); i++) {
            String newWord = s.substring(start, i + 1);
            if (!dict.contains(newWord)) {
                continue;
            }
            for (String word : wordBreakUtil(s, dict, dp, i + 1, max)) {
                words.add(word.isEmpty() ? newWord : newWord + " " + word);
            }
        }
        dp.put(start, words);
        return words;
    }

    /**
     * Check if any one solution exists.
     * https://leetcode.com/problems/word-break/
     */
    public boolean wordBreakTopDownOneSolution(String s, Set<String> wordDict) {
        Map<Integer, Boolean> dp = new HashMap<>();
        return wordBreakTopDownOneSolutionUtil(s, wordDict, 0, maxWordLength(wordDict), dp);
    }

    private boolean wordBreakTopDownOneSolutionUtil(String s, Set<String> dict, int start, int max, Map<Integer, Boolean> dp) {
        if (start == s.length()) {
            return true;
        }

        Boolean cached = dp.get(start);
        if (cached != null) {
            return cached;
        }

        for (int i = start; i < start + max && i < s.length(); i++) {
            if (dict.contains(s.substring(start, i + 1))
                    && wordBreakTopDownOneSolutionUtil(s, dict, i + 1, max, dp)) {
                dp.put(start, true);
                return true;
            }
        }
        dp.put(start, false);
        return false;
    }

    private static int maxWordLength(Set<String> dict) {
        int max = 0;
        for (String word : dict) {
            max = Math.max(max, word.length());
        }
        return max;
    }

    /**
     * Bottom up version: T[i] is true if s[0..i) can be split into dictionary words.
     */
    public boolean wordBreakBottomUp(String s, List<String> wordList) {
        boolean[] T = new boolean[s.length() + 1];
        Set<String> set = new HashSet<>(wordList);
        T[0] = true;
        for (int i = 1; i <= s.length(); i++) {
            for (int j = 0; j < i; j++) {
                if (T[j] && set.contains(s.substring(j, i))) {
                    T[i] = true;
                    break;
                }
            }
        }
        return T[s.length()];
    }

    public static void main(String[] args) {
        Set<String> dictionary = Set.of("I", "like", "had", "play", "to");
        String str = "Ihadliketoplay";
        BreakMultipleWordsWithNoSpaceIntoSpace bmw = new BreakMultipleWordsWithNoSpaceIntoSpace();
        System.out.println(bmw.breakWordDP(str, dictionary));
        System.out.println(bmw.breakWord(str.toCharArray(), 0, dictionary));
        System.out.println(bmw.wordBreakTopDown(str, dictionary));
    }
}
