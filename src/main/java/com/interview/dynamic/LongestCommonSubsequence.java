package com.interview.dynamic;

/**
 * Longest common subsequence of two strings.
 * <p>
 * DP: temp[i][j] is the LCS of str1[0..i) and str2[0..j). Time O(m*n), space O(m*n).
 * The recursive version is exponential.
 * <p>
 * http://www.geeksforgeeks.org/dynamic-programming-set-4-longest-common-subsequence/
 */
public class LongestCommonSubsequence {

    /**
     * Recursive LCS of str1[len1..] and str2[len2..].
     */
    public int lcs(char[] str1, char[] str2, int len1, int len2) {
        if (len1 == str1.length || len2 == str2.length) {
            return 0;
        }
        if (str1[len1] == str2[len2]) {
            return 1 + lcs(str1, str2, len1 + 1, len2 + 1);
        }
        return Math.max(lcs(str1, str2, len1 + 1, len2), lcs(str1, str2, len1, len2 + 1));
    }

    public int lcsDynamic(char[] str1, char[] str2) {
        int[][] temp = new int[str1.length + 1][str2.length + 1];
        for (int i = 1; i < temp.length; i++) {
            for (int j = 1; j < temp[i].length; j++) {
                if (str1[i - 1] == str2[j - 1]) {
                    temp[i][j] = temp[i - 1][j - 1] + 1;
                } else {
                    temp[i][j] = Math.max(temp[i][j - 1], temp[i - 1][j]);
                }
            }
        }
        return temp[str1.length][str2.length];
    }

    public static void main(String[] args) {
        LongestCommonSubsequence lcs = new LongestCommonSubsequence();
        String str1 = "ABCDGHLQR";
        String str2 = "AEDPHR";

        System.out.println(lcs.lcsDynamic(str1.toCharArray(), str2.toCharArray()));
        System.out.println(lcs.lcs(str1.toCharArray(), str2.toCharArray(), 0, 0));
    }
}
