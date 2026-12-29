package com.interview.dynamic;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Date 12/22/2015
 * @author mohan rao
 *
 * Given stock prices for certain days and at most k transactions how to buy and sell
 * to maximize profit.
 *
 * Time complexity - O(number of transactions * number of days)
 * Space complexity - O(number of transactions * number of days)
 *
 * https://leetcode.com/discuss/15153/a-clean-dp-solution-which-generalizes-to-k-transactions
 */
public class StockBuySellKTransactions {

    /**
     * Below solution is accepted by leetcode and runs in space proportional to prices length.
     */
    public int maxProfitLinearSpace(int k, int[] prices) {
        if (k <= 0 || prices.length == 0) {
            return 0;
        }

        //with at least n/2 transactions every upward move can be taken, so no DP is needed
        if (k >= prices.length / 2) {
            return allTimeProfit(prices);
        }
        int[] T = new int[prices.length];
        int[] prev = new int[prices.length];
        for (int i = 1; i <= k; i++) {
            int maxDiff = -prices[0];
            for (int j = 1; j < prices.length; j++) {
                T[j] = Math.max(T[j - 1], maxDiff + prices[j]);
                maxDiff = Math.max(maxDiff, prev[j] - prices[j]);
            }
            //swap rows: this round's T becomes prev for the next round (T is fully overwritten next round)
            int[] tmp = prev;
            prev = T;
            T = tmp;
        }
        return prev[prev.length - 1];
    }

    /**
     * Profit with unlimited transactions: the sum of every positive day to day change.
     */
    public int allTimeProfit(int[] arr) {
        int profit = 0;
        for (int i = 1; i < arr.length; i++) {
            profit += Math.max(0, arr[i] - arr[i - 1]);
        }
        return profit;
    }

    /**
     * This is faster method which does optimization on slower method
     * Time complexity here is O(K * number of days)
     *
     * Formula is
     * T[i][j] = max(T[i][j-1], prices[j] + maxDiff)
     * maxDiff = max(maxDiff, T[i-1][j] - prices[j])
     */
    public int maxProfit(int[] prices, int K) {
        if (K <= 0 || prices.length == 0) {
            return 0;
        }
        int[][] T = new int[K + 1][prices.length];

        for (int i = 1; i < T.length; i++) {
            int maxDiff = -prices[0];
            for (int j = 1; j < T[0].length; j++) {
                T[i][j] = Math.max(T[i][j - 1], prices[j] + maxDiff);
                maxDiff = Math.max(maxDiff, T[i - 1][j] - prices[j]);
            }
        }
        printActualSolution(T, prices);
        return T[K][prices.length - 1];
    }

    /**
     * This is slow method but easier to understand.
     * Time complexity is O(k * number of days ^ 2)
     * T[i][j] = max(T[i][j-1], max(prices[j] - prices[m] + T[i-1][m])) where m is 0...j-1
     */
    public int maxProfitSlowSolution(int[] prices, int K) {
        if (K <= 0 || prices.length == 0) {
            return 0;
        }
        int[][] T = new int[K + 1][prices.length];

        for (int i = 1; i < T.length; i++) {
            for (int j = 1; j < T[0].length; j++) {
                int maxVal = 0;
                for (int m = 0; m < j; m++) {
                    maxVal = Math.max(maxVal, prices[j] - prices[m] + T[i - 1][m]);
                }
                T[i][j] = Math.max(T[i][j - 1], maxVal);
            }
        }
        printActualSolution(T, prices);
        return T[K][prices.length - 1];
    }

    public void printActualSolution(int[][] T, int[] prices) {
        int i = T.length - 1;
        int j = T[0].length - 1;

        Deque<Integer> stack = new ArrayDeque<>();
        while (i != 0 && j != 0) {
            if (T[i][j] == T[i][j - 1]) {
                j = j - 1;
            } else {
                //we sold on day j; find the buy day k with T[i][j] = prices[j] - prices[k] + T[i-1][k]
                stack.addFirst(j);
                int maxDiff = T[i][j] - prices[j];
                boolean found = false;
                for (int k = j - 1; k >= 0; k--) {
                    if (T[i - 1][k] - prices[k] == maxDiff) {
                        i = i - 1;
                        j = k;
                        stack.addFirst(j);
                        found = true;
                        break;
                    }
                }
                if (!found) {
                    throw new IllegalStateException("DP table is inconsistent with prices");
                }
            }
        }

        while (!stack.isEmpty()) {
            System.out.println("Buy at price " + prices[stack.pollFirst()]);
            System.out.println("Sell at price " + prices[stack.pollFirst()]);
        }
    }

    public static void main(String[] args) {
        StockBuySellKTransactions sbt = new StockBuySellKTransactions();
        int[] prices = {2, 5, 7, 1, 4, 3, 1, 3};

        System.out.println("Max profit fast solution " + sbt.maxProfit(prices, 3));
        System.out.println("Max profit slow solution " + sbt.maxProfitSlowSolution(prices, 3));
        System.out.println("Max profit linear space " + sbt.maxProfitLinearSpace(3, prices));
    }
}
