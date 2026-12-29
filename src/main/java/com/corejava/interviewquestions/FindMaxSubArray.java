package com.corejava.interviewquestions;

/**
 * Side length of the largest square sub-matrix containing only 1s.
 * dp[i][j] = side of the largest all-1 square whose bottom-right corner is (i-1, j-1)
 *          = 1 + min(top, left, top-left) when the cell is 1.
 * O(rows * cols) time and space.
 */
public class FindMaxSubArray {
    public static int maxSubArra(int[][] array) {
        if (array.length == 0 || array[0].length == 0) {
            return 0;
        }
        int rows = array.length;
        int cols = array[0].length;
        int[][] dp = new int[rows + 1][cols + 1];
        int best = 0;
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= cols; j++) {
                if (array[i - 1][j - 1] == 1) {
                    dp[i][j] = 1 + Math.min(dp[i - 1][j - 1], Math.min(dp[i - 1][j], dp[i][j - 1]));
                    best = Math.max(best, dp[i][j]);
                }
            }
        }
        return best;
    }

    public static void main(String[] args) {
        int[][] array = {{0, 1, 1, 0},
                         {1, 1, 1, 1},
                         {1, 1, 1, 1},
                         {1, 1, 0, 0}};
        System.out.println("maxSubArra = " + maxSubArra(array)); // 2
    }
}
