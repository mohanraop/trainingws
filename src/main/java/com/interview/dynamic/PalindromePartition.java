package com.interview.dynamic;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Date 04/03/2016
 * @author mohan rao
 *
 * Partitioning the string into palindromes.
 * minCut: O(n^2) time and space. partition: memoized on start index, output sensitive.
 *
 * https://leetcode.com/problems/palindrome-partitioning/
 * https://leetcode.com/problems/palindrome-partitioning-ii/
 */
public class PalindromePartition {

    /**
     * Given a string s, partition s such that every substring of the partition is a palindrome.
     * Return the minimum cuts needed for a palindrome partitioning of s.
     * isPal[i][j] is true when str[j..i] is a palindrome; cut[i] is the min cuts for str[0..i].
     * https://leetcode.com/problems/palindrome-partitioning-ii/
     */
    public int minCut(String str) {
        int n = str.length();
        if (n == 0) {
            return 0;
        }

        int[] cut = new int[n];
        boolean[][] isPal = new boolean[n][n];
        for (int i = 1; i < n; i++) {
            int min = i;
            for (int j = 0; j <= i; j++) {
                if (str.charAt(i) == str.charAt(j) && (i <= j + 1 || isPal[i - 1][j + 1])) {
                    isPal[i][j] = true;
                    min = Math.min(min, j == 0 ? 0 : 1 + cut[j - 1]);
                }
            }
            cut[i] = min;
        }
        return cut[n - 1];
    }

    /**
     * Given a string s, partition s such that every substring of the partition is a palindrome.
     * https://leetcode.com/problems/palindrome-partitioning/
     */
    public List<List<String>> partition(String s) {
        Map<Integer, List<List<String>>> dp = new HashMap<>();
        return new ArrayList<>(partitionUtil(s, dp, 0));
    }

    private List<List<String>> partitionUtil(String s, Map<Integer, List<List<String>>> dp, int start) {
        if (start == s.length()) {
            return List.of(List.of());
        }

        List<List<String>> cached = dp.get(start);
        if (cached != null) {
            return cached;
        }

        List<List<String>> words = new ArrayList<>();
        for (int i = start; i < s.length(); i++) {
            if (!isPalindrome(s, start, i)) {
                continue;
            }
            String newWord = s.substring(start, i + 1);
            for (List<String> rest : partitionUtil(s, dp, i + 1)) {
                List<String> l1 = new ArrayList<>(rest.size() + 1);
                l1.add(newWord);
                l1.addAll(rest);
                words.add(l1);
            }
        }
        dp.put(start, words);
        return words;
    }

    private boolean isPalindrome(String str, int r, int t) {
        while (r < t) {
            if (str.charAt(r) != str.charAt(t)) {
                return false;
            }
            r++;
            t--;
        }
        return true;
    }

    public static void main(String[] args) {
        PalindromePartition pp = new PalindromePartition();
        System.out.println(pp.partition("aab"));
        System.out.println(pp.minCut("ABCCDCCLMLCCD"));
    }
}
