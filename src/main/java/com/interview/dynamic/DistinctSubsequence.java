package com.interview.dynamic;

/**
 * Date 03/20/2016
 * @author mohan rao
 *
 * Given a string S and a string T, count the number of distinct subsequences of T in S.
 *
 * T[i][j] = number of ways t[0..i) appears as a subsequence of s[0..j).
 * Time complexity O(n*m)
 * Space complexity O(n*m)
 *
 * https://leetcode.com/problems/distinct-subsequences/
 */
public class DistinctSubsequence {

    public int numDistinct(String s, String t) {
        int[][] T = new int[t.length() + 1][s.length() + 1];
        //the empty string is a subsequence of every prefix of s exactly once
        for (int i = 0; i < T[0].length; i++) {
            T[0][i] = 1;
        }
        for (int i = 1; i < T.length; i++) {
            for (int j = 1; j < T[0].length; j++) {
                T[i][j] = T[i][j - 1];
                if (s.charAt(j - 1) == t.charAt(i - 1)) {
                    T[i][j] += T[i - 1][j - 1];
                }
            }
        }
        return T[t.length()][s.length()];
    }

    public static void main(String[] args) {
        DistinctSubsequence ds = new DistinctSubsequence();
        System.out.println(ds.numDistinct("abdacgblc", "abc"));
    }
}
