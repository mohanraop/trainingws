package com.interview.dynamic;

/**
 * Egg dropping puzzle: minimum number of drops needed in the worst case to find the critical
 * floor with the given number of eggs and floors.
 * <p>
 * T[e][f] = 1 + min over k of max(T[e-1][k-1] (egg breaks), T[e][f-k] (egg survives)).
 * DP: time O(eggs * floors^2), space O(eggs * floors). The recursive version is exponential.
 * <p>
 * http://www.geeksforgeeks.org/dynamic-programming-set-11-egg-dropping-puzzle/
 */
public class EggDropping {

    public int calculate(int eggs, int floors) {
        if (eggs <= 0 || floors <= 0) {
            return 0;
        }
        int[][] T = new int[eggs + 1][floors + 1];
        for (int i = 0; i <= floors; i++) {
            T[1][i] = i;
        }

        for (int e = 2; e <= eggs; e++) {
            for (int f = 1; f <= floors; f++) {
                T[e][f] = Integer.MAX_VALUE;
                for (int k = 1; k <= f; k++) {
                    int c = 1 + Math.max(T[e - 1][k - 1], T[e][f - k]);
                    T[e][f] = Math.min(T[e][f], c);
                }
            }
        }
        return T[eggs][floors];
    }

    public int calculateRecursive(int eggs, int floors) {
        if (eggs == 1 || floors == 0) {
            return floors;
        }
        int min = Integer.MAX_VALUE;
        for (int i = 1; i <= floors; i++) {
            int val = 1 + Math.max(calculateRecursive(eggs - 1, i - 1), calculateRecursive(eggs, floors - i));
            min = Math.min(min, val);
        }
        return min;
    }

    public static void main(String[] args) {
        EggDropping ed = new EggDropping();
        System.out.println(ed.calculate(3, 100));
        System.out.println(ed.calculateRecursive(2, 10) + " " + ed.calculate(2, 10));
    }
}
