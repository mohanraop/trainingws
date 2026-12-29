package com.interview.dynamic;

/**
 * @author mohan rao
 * http://www.geeksforgeeks.org/dice-throw-problem/
 *
 * Number of ways to get sum k by throwing n dice with f faces each.
 * This solution assumes that 1,2,1 is different from 2,1,1 which is different from 1,1 2
 * so total 3 ways are possible
 *
 * T[i][j] = sum over face l of T[i-1][j-l]. Time O(n * k * f), space O(n * k).
 */
public class DiceThrowWays {

    public int numberOfWays(int n, int f, int k) {
        if (n < 0 || k < 0) {
            return 0;
        }
        int[][] T = new int[n + 1][k + 1];
        T[0][0] = 1;

        for (int i = 1; i <= n; i++) {
            //with i dice the sum is at least i and at most i*f
            for (int j = i; j <= i * f && j <= k; j++) {
                for (int l = 1; l <= f && l <= j; l++) {
                    T[i][j] += T[i - 1][j - l];
                }
            }
        }
        return T[n][k];
    }

    public static void main(String[] args) {
        DiceThrowWays dtw = new DiceThrowWays();
        System.out.println(dtw.numberOfWays(3, 3, 6));
    }
}
