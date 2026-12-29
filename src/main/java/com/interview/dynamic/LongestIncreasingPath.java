package com.interview.dynamic;

/**
 * Date 03/10/2016
 * @author mohan rao
 *
 * Given a 2D matrix find longest increasing path length in this matrix.
 * DFS from every cell with memoization: distance[i][j] is the longest increasing path starting at (i, j).
 *
 * Time complexity is O(n*m)
 * Space complexity is O(n*m)
 *
 * Reference
 * https://leetcode.com/problems/longest-increasing-path-in-a-matrix/
 */
public class LongestIncreasingPath {

    private static final int[][] DIRECTIONS = {{-1, 0}, {0, -1}, {1, 0}, {0, 1}};

    public int longestIncreasingPath(int[][] matrix) {
        if (matrix.length == 0 || matrix[0].length == 0) {
            return 0;
        }
        int[][] distance = new int[matrix.length][matrix[0].length];
        int max = 1;
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                max = Math.max(max, dfs(matrix, i, j, distance, Long.MIN_VALUE));
            }
        }
        return max;
    }

    /**
     * Longest increasing path starting at (i, j), or 0 if (i, j) is out of bounds or not greater than prev.
     * prev is a long so that a cell holding Integer.MIN_VALUE is still accepted as a start.
     */
    int dfs(int[][] matrix, int i, int j, int[][] distance, long prev) {
        if (i < 0 || i >= matrix.length || j < 0 || j >= matrix[i].length) {
            return 0;
        }

        if (matrix[i][j] <= prev) {
            return 0;
        }

        if (distance[i][j] != 0) {
            return distance[i][j];
        }

        int best = 0;
        for (int[] d : DIRECTIONS) {
            best = Math.max(best, dfs(matrix, i + d[0], j + d[1], distance, matrix[i][j]));
        }
        distance[i][j] = 1 + best;
        return distance[i][j];
    }

    public static void main(String[] args) {
        LongestIncreasingPath lip = new LongestIncreasingPath();
        int[][] input = {{9, 9, 4}, {6, 6, 8}, {2, 1, 1}};
        int[][] input1 = {{3, 4, 5}, {3, 2, 6}, {2, 2, 1}};
        System.out.println(lip.longestIncreasingPath(input));
        System.out.println(lip.longestIncreasingPath(input1));
    }
}
