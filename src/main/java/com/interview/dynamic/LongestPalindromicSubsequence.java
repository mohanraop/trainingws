package com.interview.dynamic;

/**
 * Date 08/01/2014
 * @author mohan rao
 *
 * Given a string find longest palindromic subsequence in this string.
 * T[i][j] is the LPS length of str[i..j].
 *
 * Time complexity - O(n^2)
 * Space complexity - O(n^2)
 *
 * Youtube link - https://youtu.be/_nCsPn7_OgI
 *
 * References
 * http://www.geeksforgeeks.org/dynamic-programming-set-12-longest-palindromic-subsequence/
 */
public class LongestPalindromicSubsequence {

    public int calculate1(char[] str) {
        int n = str.length;
        if (n == 0) {
            return 0;
        }
        int[][] T = new int[n][n];
        for (int i = 0; i < n; i++) {
            T[i][i] = 1;
        }
        for (int l = 2; l <= n; l++) {
            for (int i = 0; i < n - l + 1; i++) {
                int j = i + l - 1;
                if (str[i] == str[j]) {
                    //for l == 2 the inner range is empty and T[i+1][j-1] is still 0
                    T[i][j] = T[i + 1][j - 1] + 2;
                } else {
                    T[i][j] = Math.max(T[i + 1][j], T[i][j - 1]);
                }
            }
        }
        return T[0][n - 1];
    }

    /**
     * Recursive (exponential) version on str[start..start+len).
     */
    public int calculateRecursive(char[] str, int start, int len) {
        if (len <= 1) {
            return Math.max(len, 0);
        }
        if (str[start] == str[start + len - 1]) {
            return 2 + calculateRecursive(str, start + 1, len - 2);
        }
        return Math.max(calculateRecursive(str, start + 1, len - 1), calculateRecursive(str, start, len - 1));
    }

    public static void main(String[] args) {
        LongestPalindromicSubsequence lps = new LongestPalindromicSubsequence();
        String str = "agbdba";
        int r1 = lps.calculateRecursive(str.toCharArray(), 0, str.length());
        int r2 = lps.calculate1(str.toCharArray());
        System.out.println(r1 + " " + r2);
    }
}
