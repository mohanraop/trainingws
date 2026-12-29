package com.interview.dynamic;

import java.util.ArrayList;
import java.util.List;

/**
 * @Date 08/01/2014
 * @author mohan rao
 *
 * Given a total and coins of certain denominations find number of ways total
 * can be formed from coins assuming infinity supply of coins. Order of coins does not matter.
 *
 * Time complexity O(coins * total). Space O(coins * total), or O(total) for the space efficient version.
 *
 * References:
 * http://www.geeksforgeeks.org/dynamic-programming-set-7-coin-change/
 */
public class CoinChanging {

    public int numberOfSolutions(int total, int[] coins) {
        int[][] temp = new int[coins.length + 1][total + 1];
        for (int i = 0; i <= coins.length; i++) {
            temp[i][0] = 1;
        }
        for (int i = 1; i <= coins.length; i++) {
            for (int j = 1; j <= total; j++) {
                if (coins[i - 1] > j) {
                    temp[i][j] = temp[i - 1][j];
                } else {
                    temp[i][j] = temp[i][j - coins[i - 1]] + temp[i - 1][j];
                }
            }
        }
        return temp[coins.length][total];
    }

    /**
     * Space efficient DP solution
     */
    public int numberOfSolutionsOnSpace(int total, int[] arr) {
        int[] temp = new int[total + 1];
        temp[0] = 1;
        for (int coin : arr) {
            for (int j = coin; j <= total; j++) {
                temp[j] += temp[j - coin];
            }
        }
        return temp[total];
    }

    /**
     * This method actually prints all the combination. It takes exponential time.
     */
    public void printCoinChangingSolution(int total, int[] coins) {
        List<Integer> result = new ArrayList<>();
        printActualSolution(result, total, coins, 0);
    }

    private void printActualSolution(List<Integer> result, int total, int[] coins, int pos) {
        if (total == 0) {
            StringBuilder sb = new StringBuilder();
            for (int r : result) {
                sb.append(r).append(' ');
            }
            System.out.println(sb);
            return;
        }
        for (int i = pos; i < coins.length; i++) {
            if (total >= coins[i]) {
                result.add(coins[i]);
                printActualSolution(result, total - coins[i], coins, i);
                result.removeLast();
            }
        }
    }

    public static void main(String[] args) {
        CoinChanging cc = new CoinChanging();
        int total = 15;
        int[] coins = {3, 4, 6, 7, 9};
        System.out.println(cc.numberOfSolutions(total, coins));
        System.out.println(cc.numberOfSolutionsOnSpace(total, coins));
        cc.printCoinChangingSolution(total, coins);
    }
}
