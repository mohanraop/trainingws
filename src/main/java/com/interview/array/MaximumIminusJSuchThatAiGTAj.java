package com.interview.array;

/**
 * Given an array, find the maximum j - i such that arr[j] &gt; arr[i] (i &lt; j).
 *
 * lhs[i] is the index of the minimum of arr[0..i] and rhs[j] the index of the maximum of arr[j..n-1].
 * Walk both arrays like a merge: if the smallest value so far on the left is below the largest value from j on,
 * j can be pushed further right; otherwise i must move right.
 *
 * Time complexity O(n)
 * Space complexity O(n)
 *
 * http://www.geeksforgeeks.org/given-an-array-arr-find-the-maximum-j-i-such-that-arrj-arri/
 */
public class MaximumIminusJSuchThatAiGTAj {

    public int maximumGeeks(int[] input) {
        int n = input.length;
        if (n < 2) {
            return 0;
        }
        int[] lhs = new int[n];
        int[] rhs = new int[n];
        for (int i = 1; i < n; i++) {
            lhs[i] = input[lhs[i - 1]] < input[i] ? lhs[i - 1] : i;
        }
        rhs[n - 1] = n - 1;
        for (int i = n - 2; i >= 0; i--) {
            rhs[i] = input[rhs[i + 1]] > input[i] ? rhs[i + 1] : i;
        }

        int i = 0;
        int j = 0;
        int max = 0;
        while (i < n && j < n) {
            if (input[lhs[i]] < input[rhs[j]]) {
                max = Math.max(max, j - i);
                j++;
            } else {
                i++;
            }
        }
        return max;
    }

    public static void main(String[] args) {
        MaximumIminusJSuchThatAiGTAj mj = new MaximumIminusJSuchThatAiGTAj();
        System.out.println(mj.maximumGeeks(new int[]{11, 14, 13, 1, 4, 13, 1, 10}));
        System.out.println(mj.maximumGeeks(new int[]{5, 4, 3}));
    }
}
