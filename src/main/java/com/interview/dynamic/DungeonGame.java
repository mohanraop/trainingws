package com.interview.dynamic;

/**
 * Date 03/21/2016
 * @author mohan rao
 *
 * Minimum life needed for knight to reach princess in 2D matrix.
 * health[i][j] is the minimum health needed when entering cell (i, j); filled from the bottom right.
 *
 * Time complexity O(m*n)
 * Space complexity O(m*n)
 *
 * https://leetcode.com/problems/dungeon-game/
 */
public class DungeonGame {
    public int calculateMinimumHP(int[][] dungeon) {
        if (dungeon.length == 0 || dungeon[0].length == 0) {
            return 0;
        }
        int[][] health = new int[dungeon.length][dungeon[0].length];

        int m = dungeon.length - 1;
        int n = dungeon[0].length - 1;

        health[m][n] = Math.max(1 - dungeon[m][n], 1);

        for (int i = m - 1; i >= 0; i--) {
            health[i][n] = Math.max(health[i + 1][n] - dungeon[i][n], 1);
        }

        for (int j = n - 1; j >= 0; j--) {
            health[m][j] = Math.max(health[m][j + 1] - dungeon[m][j], 1);
        }

        for (int i = m - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                int needNext = Math.min(health[i + 1][j], health[i][j + 1]);
                health[i][j] = Math.max(needNext - dungeon[i][j], 1);
            }
        }

        return health[0][0];
    }

    public static void main(String[] args) {
        DungeonGame dg = new DungeonGame();
        int[][] dungeon = {{-2, -3, 3}, {-5, -10, 1}, {10, 30, -30}};
        System.out.println(dg.calculateMinimumHP(dungeon));
    }
}
