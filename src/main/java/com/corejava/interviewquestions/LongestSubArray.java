package com.corejava.interviewquestions;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** Length of the longest contiguous sub-array that appears in both arrays (LeetCode 718), three ways. */
public class LongestSubArray {
    public static void main(String[] args) {
        int[] a = {1, 2, 8, 2, 1}, b = {8, 2, 1, 4, 7}; // [8,2,1] -> 3
        System.out.println(lengthLongestSubArray(a, b));
        System.out.println("DP=" + lengthLongestSubArrayDP(a, b));
        System.out.println(lengthLongestSubArray(new int[]{0, 0, 0}, new int[]{0, 0, 0})); // 3
        System.out.println(lengthLongestSubArray(new int[]{1, 2, 3}, new int[]{4, 5, 6})); // 0

        int[] g = {0, 0, 0, 0, 0, 0, 1, 0, 0, 0}, h = {0, 0, 0, 0, 0, 0, 0, 1, 0, 0}; // 9
        System.out.println(lengthLongestSubArray(g, h));
        System.out.println(lengthLongestSubArray2(g, h));
        System.out.println("DP=" + lengthLongestSubArrayDP(g, h));
    }

    /** Try every pair of equal starting positions and extend. O(n * m * L) worst case. */
    public static int lengthLongestSubArray2(int[] a, int[] b) {
        int ans = 0;
        Map<Integer, List<Integer>> bStarts = new HashMap<>();
        for (int j = 0; j < b.length; j++) {
            bStarts.computeIfAbsent(b[j], x -> new ArrayList<>()).add(j);
        }
        for (int i = 0; i < a.length; i++) {
            for (int j : bStarts.getOrDefault(a[i], List.of())) {
                int k = 0;
                while (i + k < a.length && j + k < b.length && a[i + k] == b[j + k]) {
                    k++;
                }
                ans = Math.max(ans, k);
            }
        }
        return ans;
    }

    /** dp[i][j] = length of the common run ending at a[i-1] and b[j-1]. O(n * m) time and space. */
    public static int lengthLongestSubArrayDP(int[] a, int[] b) {
        int[][] dp = new int[a.length + 1][b.length + 1];
        int ans = 0;
        for (int i = 1; i <= a.length; i++) {
            for (int j = 1; j <= b.length; j++) {
                if (a[i - 1] == b[j - 1]) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    ans = Math.max(ans, dp[i][j]);
                }
            }
        }
        return ans;
    }

    /**
     * Slide b against a: for each alignment offset walk the overlapping diagonal and track the longest run
     * of equal elements. Same O(n * m) time as the DP but O(1) extra space.
     */
    public static int lengthLongestSubArray(int[] a, int[] b) {
        int maxLength = 0;
        for (int offset = -(b.length - 1); offset < a.length; offset++) {
            int i = Math.max(offset, 0);
            int j = i - offset;
            int run = 0;
            for (; i < a.length && j < b.length; i++, j++) {
                run = a[i] == b[j] ? run + 1 : 0;
                maxLength = Math.max(maxLength, run);
            }
        }
        return maxLength;
    }
}
