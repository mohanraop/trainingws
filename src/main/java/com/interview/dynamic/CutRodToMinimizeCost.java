package com.interview.dynamic;

import java.util.Arrays;

/**
 * Date 07/20/2015
 * @author mohan rao
 *
 * Given a rod with markings. Cut the rod along markings but reduce the cost of cutting.
 * Cost if cutting is proportional to the length of rod being cut.
 *
 * Solve is using top down dynamic programming. Memoize minimum cost of cutting between marking
 * start to end. To calculate the value try all markings b/w start to end.
 *
 * The memo table is indexed by marking positions (with the two rod ends added as sentinels),
 * so with m markings: time O(m^3), space O(m^2), independent of the rod length.
 */
public class CutRodToMinimizeCost {

    public int cutRodToMinimizeCost(int[] markings, int total) {
        //points[0] = 0 and points[last] = total are the rod ends; the rest are the sorted markings.
        int[] sorted = markings.clone();
        Arrays.sort(sorted);
        int[] points = new int[sorted.length + 2];
        System.arraycopy(sorted, 0, points, 1, sorted.length);
        points[points.length - 1] = total;

        int[][] T = new int[points.length][points.length];
        for (int[] row : T) {
            Arrays.fill(row, -1);
        }
        return cutRodToMinimizeCost(points, 0, points.length - 1, T);
    }

    /**
     * Minimum cost to make every cut strictly between points[start] and points[end].
     */
    private int cutRodToMinimizeCost(int[] points, int start, int end, int[][] T) {
        //no marking between start and end means nothing to cut.
        if (end - start <= 1) {
            return 0;
        }
        if (T[start][end] != -1) {
            return T[start][end];
        }

        int minCost = Integer.MAX_VALUE;
        for (int k = start + 1; k < end; k++) {
            int cost = cutRodToMinimizeCost(points, start, k, T) + cutRodToMinimizeCost(points, k, end, T);
            minCost = Math.min(minCost, cost);
        }
        //cutting the piece start..end costs its length, plus the best way to cut both halves.
        T[start][end] = (points[end] - points[start]) + minCost;
        return T[start][end];
    }

    public static void main(String[] args) {
        int[] markings = {2, 3, 6, 7};
        CutRodToMinimizeCost cr = new CutRodToMinimizeCost();
        int cost = cr.cutRodToMinimizeCost(markings, 8);
        System.out.println(cost);
    }
}
