package com.interview.multiarray;

/**
 * Find the length of the longest chain of consecutive integers in an unsorted 2D array, moving only
 * up/down/left/right (non-diagonal).
 *
 * DFS where each step goes to a neighbour whose value is one less. Values strictly decrease along a chain,
 * so there are no cycles and no visited set is needed; memoizing the chain length starting at each cell
 * makes it O(rows * cols) instead of exponential (many chains can share the same suffix).
 */
public class LongestConsecutiveIntegerInUnsorted2DArray {

    private static final int[][] DIRECTIONS = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int longestConsecutiveInteger(int[][] input) {
        if (input.length == 0 || input[0].length == 0) {
            return 0;
        }
        int[][] memo = new int[input.length][input[0].length];
        int max = 0;
        for (int i = 0; i < input.length; i++) {
            for (int j = 0; j < input[i].length; j++) {
                max = Math.max(max, dfs(input, i, j, memo));
            }
        }
        return max;
    }

    /** Length of the longest chain starting at (i, j) and descending by 1 at each step. */
    private int dfs(int[][] input, int i, int j, int[][] memo) {
        if (memo[i][j] != 0) {
            return memo[i][j];
        }
        int best = 0;
        for (int[] d : DIRECTIONS) {
            int x = i + d[0];
            int y = j + d[1];
            // compare with subtraction on long to stay correct at Integer.MIN_VALUE
            if (x >= 0 && x < input.length && y >= 0 && y < input[0].length
                    && (long) input[x][y] == (long) input[i][j] - 1) {
                best = Math.max(best, dfs(input, x, y, memo));
            }
        }
        memo[i][j] = best + 1;
        return memo[i][j];
    }

    public static void main(String[] args) {
        LongestConsecutiveIntegerInUnsorted2DArray lci = new LongestConsecutiveIntegerInUnsorted2DArray();
        int[][] input = {{3, 2, 5},
                         {4, 1, 4},
                         {5, 6, 5}};
        System.out.println(lci.longestConsecutiveInteger(input));
    }
}
