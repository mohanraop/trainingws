package com.interview.dynamic;

/**
 * Paint House: costs[i][c] is the cost of painting house i with colour c; adjacent houses must have
 * different colours. Find the minimum total cost.
 * <p>
 * Top down: memoized on (house, colour), time O(n * k^2), space O(n * k).
 * Bottom up: keeps the min and second min of the previous row, time O(n * k), space O(n * k).
 * <p>
 * https://leetcode.com/problems/paint-house/
 * https://leetcode.com/problems/paint-house-ii/
 */
public class PaintHouse {

    /**
     * Works for any number of colours (3 for Paint House I, k for Paint House II).
     */
    public int minCostTopDownPainHouse1or2(int[][] costs) {
        if (costs.length == 0 || costs[0].length == 0) {
            return 0;
        }
        int k = costs[0].length;
        //dp[house][colour] = min cost of painting houses house..end when house gets colour; 0 = not computed
        int[][] dp = new int[costs.length][k];
        return minCostUtil(costs, 0, -1, k, dp);
    }

    private int minCostUtil(int[][] costs, int house, int prevColor, int k, int[][] dp) {
        if (house == costs.length) {
            return 0;
        }
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < k; i++) {
            if (i == prevColor) {
                continue;
            }
            if (dp[house][i] == 0) {
                dp[house][i] = costs[house][i] + minCostUtil(costs, house + 1, i, k, dp);
            }
            min = Math.min(min, dp[house][i]);
        }
        return min;
    }

    public int minCostBottomUpPaintHouse2(int[][] costs) {
        if (costs.length == 0 || costs[0].length == 0) {
            return 0;
        }
        int k = costs[0].length;
        int[][] dp = new int[costs.length][k];
        System.arraycopy(costs[0], 0, dp[0], 0, k);

        for (int i = 1; i < costs.length; i++) {
            MinPair p = findMinSecondMin(dp[i - 1]);
            for (int j = 0; j < k; j++) {
                //use the cheapest previous colour, unless it is the same colour as j
                int prevIndex = (j == p.minIndex()) ? p.secondMinIndex() : p.minIndex();
                dp[i][j] = costs[i][j] + dp[i - 1][prevIndex];
            }
        }
        int min = Integer.MAX_VALUE;
        for (int cost : dp[dp.length - 1]) {
            min = Math.min(min, cost);
        }
        return min;
    }

    private record MinPair(int minIndex, int secondMinIndex) {
    }

    /**
     * Indexes of the smallest and second smallest values. Requires at least 2 values.
     */
    private MinPair findMinSecondMin(int[] input) {
        if (input.length < 2) {
            throw new IllegalArgumentException("Need at least 2 colours to paint more than one house");
        }
        int minIndex;
        int secondMinIndex;
        if (input[0] < input[1]) {
            minIndex = 0;
            secondMinIndex = 1;
        } else {
            minIndex = 1;
            secondMinIndex = 0;
        }
        for (int i = 2; i < input.length; i++) {
            if (input[i] < input[minIndex]) {
                secondMinIndex = minIndex;
                minIndex = i;
            } else if (input[i] < input[secondMinIndex]) {
                secondMinIndex = i;
            }
        }
        return new MinPair(minIndex, secondMinIndex);
    }

    public static void main(String[] args) {
        PaintHouse ph = new PaintHouse();
        int[][] input = {{1, 2, 1}, {1, 4, 5}, {2, 6, 1}, {3, 3, 2}};
        System.out.println(ph.minCostBottomUpPaintHouse2(input));
        System.out.println(ph.minCostTopDownPainHouse1or2(input));
    }
}
