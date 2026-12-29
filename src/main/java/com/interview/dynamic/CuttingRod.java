package com.interview.dynamic;

/**
 * Rod cutting: price[i] is the price of a piece of length i+1. Find the max value obtainable
 * by cutting a rod of length price.length.
 * <p>
 * DP versions: time O(n^2), space O(n). The recursive version is exponential.
 * <p>
 * http://www.geeksforgeeks.org/dynamic-programming-set-13-cutting-a-rod/
 */
public class CuttingRod {

    /**
     * Unbounded knapsack style: max[j] is the best value for a rod of length j.
     */
    public int maxValue(int[] price) {
        int[] max = new int[price.length + 1];
        for (int i = 1; i <= price.length; i++) {
            for (int j = i; j <= price.length; j++) {
                max[j] = Math.max(max[j], max[j - i] + price[i - 1]);
            }
        }
        return max[price.length];
    }

    /**
     * Alternative formulation: best of selling whole or splitting into two optimally cut pieces.
     */
    public int maxValue1(int[] price) {
        int[] max = new int[price.length + 1];
        for (int i = 1; i <= price.length; i++) {
            max[i] = price[i - 1];
        }
        for (int i = 1; i <= price.length; i++) {
            for (int j = 1; j <= i / 2; j++) {
                max[i] = Math.max(max[i], max[i - j] + max[j]);
            }
        }
        return max[price.length];
    }

    public int recursiveMaxValue(int[] price, int len) {
        if (len <= 0) {
            return 0;
        }
        int maxValue = 0;
        for (int i = 0; i < len; i++) {
            maxValue = Math.max(maxValue, price[i] + recursiveMaxValue(price, len - i - 1));
        }
        return maxValue;
    }

    public static void main(String[] args) {
        CuttingRod cr = new CuttingRod();
        int[] price = {3, 5, 8, 9, 10, 20, 22, 25};
        long t1 = System.nanoTime();
        int r = cr.recursiveMaxValue(price, price.length);
        long t2 = System.nanoTime();
        System.out.println(r + " (recursive, " + (t2 - t1) / 1_000 + " us)");
        System.out.println(cr.maxValue(price));
        System.out.println(cr.maxValue1(price));
    }
}
