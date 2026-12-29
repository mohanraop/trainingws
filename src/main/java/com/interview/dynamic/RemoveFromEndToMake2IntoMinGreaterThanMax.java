package com.interview.dynamic;

/**
 * Remove the minimum number of elements from either end of the array such that 2*min > max
 * for what remains. Elements are expected to be positive.
 * <p>
 * T[i][j] is the minimum removals for input[i..j]: 0 if it already satisfies 2*min > max,
 * otherwise 1 + min(T[i+1][j], T[i][j-1]).
 * The DP fills rows i from right to left and extends j left to right, so min/max of input[i..j]
 * are maintained incrementally: time O(n^2), space O(n^2). The recursive version is exponential.
 * <p>
 * http://www.geeksforgeeks.org/remove-minimum-elements-either-side-2min-max/
 */
public class RemoveFromEndToMake2IntoMinGreaterThanMax {

    public int removeFromEnd(int[] input) {
        return removeFromEnd(input, 0, input.length - 1);
    }

    private int removeFromEnd(int[] input, int low, int high) {
        if (low > high) {
            return input.length;
        }
        int min = min(input, low, high);
        int max = max(input, low, high);
        if (2L * min > max) {
            return 0;
        }

        return Math.min(removeFromEnd(input, low, high - 1), removeFromEnd(input, low + 1, high)) + 1;
    }

    private int min(int[] input, int low, int high) {
        int min = Integer.MAX_VALUE;
        for (int i = low; i <= high; i++) {
            min = Math.min(min, input[i]);
        }
        return min;
    }

    private int max(int[] input, int low, int high) {
        int max = Integer.MIN_VALUE;
        for (int i = low; i <= high; i++) {
            max = Math.max(max, input[i]);
        }
        return max;
    }

    public int removeFromEndDynamic(int[] input) {
        int n = input.length;
        if (n == 0) {
            return 0;
        }
        int[][] T = new int[n][n];
        for (int i = n - 1; i >= 0; i--) {
            int min = Integer.MAX_VALUE;
            int max = Integer.MIN_VALUE;
            for (int j = i; j < n; j++) {
                min = Math.min(min, input[j]);
                max = Math.max(max, input[j]);
                if (2L * min > max) {
                    T[i][j] = 0;
                } else if (i == j) {
                    T[i][j] = 1; //single non positive element has to go
                } else {
                    //T[i+1][j] was filled in the previous row, T[i][j-1] earlier in this row
                    T[i][j] = Math.min(T[i + 1][j], T[i][j - 1]) + 1;
                }
            }
        }
        return T[0][n - 1];
    }

    public static void main(String[] args) {
        int[] input = {5, 1, 3, 1, 3, 8, 3};
        RemoveFromEndToMake2IntoMinGreaterThanMax rme = new RemoveFromEndToMake2IntoMinGreaterThanMax();
        System.out.println(rme.removeFromEnd(input));
        System.out.println(rme.removeFromEndDynamic(input));
    }
}
