package com.interview.array;

/**
 * Given an array of citations (each citation is a non-negative integer) of a researcher,
 * write a function to compute the researcher's h-index.
 *
 * Counting sort: bucket papers by citation count (capping at n, since h can never exceed n), then scan the
 * buckets keeping track of how many papers have at least i citations.
 *
 * Time complexity O(n)
 * Space complexity O(n)
 *
 * https://leetcode.com/problems/h-index/
 */
public class HIndex {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int[] count = new int[n + 1];
        for (int c : citations) {
            count[Math.min(c, n)]++;
        }

        //scan from the top: papersWithAtLeast is the number of papers with i or more citations.
        int papersWithAtLeast = 0;
        for (int i = n; i >= 0; i--) {
            papersWithAtLeast += count[i];
            if (papersWithAtLeast >= i) {
                return i;
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        HIndex hi = new HIndex();
        int[] input = {0, 1, 1, 1, 1, 6, 7, 8};
        System.out.println(hi.hIndex(input));
    }
}
