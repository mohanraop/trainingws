package com.corejava.leetcode.easy;

/** LeetCode 121: best single buy-then-sell profit. Brute force O(n^2) and one-pass O(n). */
public class BestTimetoBuyandSellStock {
    public static void main(String[] args) {
        int[] prices = {7, 1, 5, 3, 6, 4};
        BestTimetoBuyandSellStock bbs = new BestTimetoBuyandSellStock();
        System.out.println(bbs.maxProfit(prices));          // 5
        System.out.println(bbs.maxProfitEfficient(prices)); // 5
        System.out.println(bbs.maxProfitEfficient(new int[]{7, 6, 4, 3, 1})); // 0
    }

    /** Tries every buy/sell pair. O(n^2) time. */
    public int maxProfit(int[] prices) {
        int profit = 0;
        for (int i = 0; i < prices.length; i++) {
            for (int j = i + 1; j < prices.length; j++) {
                profit = Math.max(profit, prices[j] - prices[i]);
            }
        }
        return profit;
    }

    /** Tracks the lowest price so far; selling today earns today - lowest. O(n) time, O(1) space. */
    public int maxProfitEfficient(int[] prices) {
        int lowestSoFar = Integer.MAX_VALUE;
        int bestProfit = 0;
        for (int price : prices) {
            lowestSoFar = Math.min(lowestSoFar, price);
            bestProfit = Math.max(bestProfit, price - lowestSoFar);
        }
        return bestProfit;
    }
}
/*
You are given an array prices where prices[i] is the price of a given stock on the ith day.

You want to maximize your profit by choosing a single day to buy one stock and choosing a different day in the future to sell that stock.

Return the maximum profit you can achieve from this transaction. If you cannot achieve any profit, return 0.



Example 1:

Input: prices = [7,1,5,3,6,4]
Output: 5
Explanation: Buy on day 2 (price = 1) and sell on day 5 (price = 6), profit = 6-1 = 5.
Note that buying on day 2 and selling on day 1 is not allowed because you must buy before you sell.
Example 2:

Input: prices = [7,6,4,3,1]
Output: 0
Explanation: In this case, no transactions are done and the max profit = 0.


Constraints:

1 <= prices.length <= 10^5
0 <= prices[i] <= 10^4

 */