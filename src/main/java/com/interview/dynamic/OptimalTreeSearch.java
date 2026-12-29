package com.interview.dynamic;

/**
 * Optimal binary search tree: given sorted keys and their search frequencies, build the BST with the
 * minimum total search cost (sum of frequency * depth).
 * <p>
 * T[i][j] is the min cost for keys i..j = sum(freq[i..j]) + min over root k of T[i][k-1] + T[k+1][j].
 * Range sums come from a prefix sum array. DP: time O(n^3), space O(n^2). The recursive version is exponential.
 * <p>
 * http://www.geeksforgeeks.org/dynamic-programming-set-24-optimal-binary-search-tree/
 */
public class OptimalTreeSearch {

    public int minCostRec(int[] input, int[] freq) {
        return minCostRec(input, freq, 0, input.length - 1, 1);
    }

    private int minCostRec(int[] input, int[] freq, int low, int high, int level) {
        if (low > high) {
            return 0;
        }

        int min = Integer.MAX_VALUE;
        for (int i = low; i <= high; i++) {
            int val = minCostRec(input, freq, low, i - 1, level + 1)
                    + minCostRec(input, freq, i + 1, high, level + 1)
                    + level * freq[i];
            min = Math.min(min, val);
        }
        return min;
    }

    public int minCost(int[] input, int[] freq) {
        int n = input.length;
        if (n == 0) {
            return 0;
        }
        int[] prefix = new int[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + freq[i];
        }

        int[][] T = new int[n][n];
        for (int i = 0; i < n; i++) {
            T[i][i] = freq[i];
        }

        for (int l = 2; l <= n; l++) {
            for (int i = 0; i <= n - l; i++) {
                int j = i + l - 1;
                T[i][j] = Integer.MAX_VALUE;
                //every key in i..j goes one level deeper under the chosen root
                int sum = prefix[j + 1] - prefix[i];

                for (int k = i; k <= j; k++) {
                    int val = sum + (k == i ? 0 : T[i][k - 1]) + (k == j ? 0 : T[k + 1][j]);
                    T[i][j] = Math.min(T[i][j], val);
                }
            }
        }
        return T[0][n - 1];
    }

    public static void main(String[] args) {
        int[] input = {10, 12, 20, 35, 46};
        int[] freq = {34, 8, 50, 21, 16};
        OptimalTreeSearch ots = new OptimalTreeSearch();
        System.out.println(ots.minCost(input, freq));
        System.out.println(ots.minCostRec(input, freq));
    }
}
