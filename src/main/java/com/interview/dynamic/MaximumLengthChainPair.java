package com.interview.dynamic;

import java.util.Arrays;

/**
 * Maximum length chain of pairs: pair (c, d) can follow (a, b) if b < c. Find the longest chain.
 * <p>
 * Sort pairs by first element, then apply a longest increasing subsequence style DP:
 * T[i] is the longest chain ending with pair i. Time O(n^2), space O(n).
 * <p>
 * http://www.geeksforgeeks.org/dynamic-programming-set-20-maximum-length-chain-of-pairs/
 */
public class MaximumLengthChainPair {

    record Pair(int a, int b) implements Comparable<Pair> {
        @Override
        public int compareTo(Pair o) {
            return Integer.compare(this.a, o.a);
        }
    }

    public int maxLength(Pair[] input) {
        //sort a copy so the caller's array is left untouched
        Pair[] arr = input.clone();
        Arrays.sort(arr);

        int[] T = new int[arr.length];
        Arrays.fill(T, 1);
        int max = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < i; j++) {
                if (arr[j].b() < arr[i].a()) {
                    T[i] = Math.max(T[j] + 1, T[i]);
                }
            }
            max = Math.max(max, T[i]);
        }
        return max;
    }

    public static void main(String[] args) {
        Pair[] arr = {new Pair(5, 7), new Pair(2, 3), new Pair(2, 6),
                new Pair(9, 11), new Pair(8, 10), new Pair(11, 14)};
        MaximumLengthChainPair mlcp = new MaximumLengthChainPair();
        System.out.println(mlcp.maxLength(arr));
    }
}
