package com.interview.dynamic;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/**
 * Date 08/12/2013
 * @author mohan rao
 *
 * Given a total and coins of certain denomination with infinite supply, what is the minimum number
 * of coins it takes to form this total.
 *
 * Time complexity - O(coins.size * total)
 * Space complexity - O(total)
 *
 * Youtube video -
 * Topdown DP - https://youtu.be/Kf_M7RdHr1M
 * Bottom up DP - https://youtu.be/Y0ZqKpToTic
 */
public class CoinChangingMinimumCoin {

    /**
     * Top down dynamic programing. Using map to store intermediate results.
     * Returns Integer.MAX_VALUE if total cannot be formed with given coins
     */
    public int minimumCoinTopDown(int total, int[] coins, Map<Integer, Integer> map) {

        //if total is 0 then there is nothing to do. return 0.
        if (total == 0) {
            return 0;
        }

        //if map contains the result means we calculated it before. Lets return that value.
        Integer cached = map.get(total);
        if (cached != null) {
            return cached;
        }

        //iterate through all coins and see which one gives best result.
        int min = Integer.MAX_VALUE;
        for (int coin : coins) {
            //if value of coin is greater than total we are looking for just continue.
            if (coin > total) {
                continue;
            }
            //recurse with total - coin as new total and keep the best answer.
            min = Math.min(min, minimumCoinTopDown(total - coin, coins, map));
        }

        //if min is MAX_VAL dont change it (no solution). Otherwise add 1 for the coin picked.
        min = (min == Integer.MAX_VALUE ? min : min + 1);

        //memoize the minimum for current total.
        map.put(total, min);
        return min;
    }

    /**
     * Bottom up way of solving this problem.
     * Unreachable totals are kept at Integer.MAX_VALUE - 1 so that T[x] + 1 never overflows.
     * Returns Integer.MAX_VALUE - 1 if solution is not possible.
     */
    public int minimumCoinBottomUp(int total, int[] coins) {
        int[] T = new int[total + 1];
        int[] R = new int[total + 1];
        Arrays.fill(T, 1, T.length, Integer.MAX_VALUE - 1);
        Arrays.fill(R, -1);
        for (int j = 0; j < coins.length; j++) {
            for (int i = coins[j]; i <= total; i++) {
                if (T[i - coins[j]] + 1 < T[i]) {
                    T[i] = 1 + T[i - coins[j]];
                    R[i] = j;
                }
            }
        }
        printCoinCombination(R, coins);
        return T[total];
    }

    private void printCoinCombination(int[] R, int[] coins) {
        if (R.length == 1) {
            System.out.println("Total is 0, no coins needed");
            return;
        }
        if (R[R.length - 1] == -1) {
            System.out.println("No solution is possible");
            return;
        }
        int start = R.length - 1;
        StringBuilder sb = new StringBuilder("Coins used to form total ");
        while (start != 0) {
            int j = R[start];
            sb.append(coins[j]).append(' ');
            start = start - coins[j];
        }
        System.out.println(sb);
    }

    public static void main(String[] args) {
        int total = 13;
        int[] coins = {7, 3, 2, 6};
        CoinChangingMinimumCoin cc = new CoinChangingMinimumCoin();
        Map<Integer, Integer> map = new HashMap<>();
        int topDownValue = cc.minimumCoinTopDown(total, coins, map);
        int bottomUpValue = cc.minimumCoinBottomUp(total, coins);

        System.out.printf("Bottom up and top down result %d %d%n", bottomUpValue, topDownValue);
    }
}
