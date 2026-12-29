package com.interview.dynamic;

/**
 * Side length of the largest square sub matrix with all 1s in a binary matrix.
 * <p>
 * result[i][j] is the side of the largest all 1s square whose bottom right corner is (i, j):
 * 1 + min(top, top-left, left) when arr[i][j] is 1. Time O(m*n), space O(m*n).
 * <p>
 * http://www.geeksforgeeks.org/maximum-size-sub-matrix-with-all-1s-in-a-binary-matrix/
 */
public class MaximumSizeSubMatrix {

    private int min(int a, int b, int c) {
        return Math.min(Math.min(a, b), c);
    }

    public int maxSize(int[][] arr) {
        if (arr.length == 0 || arr[0].length == 0) {
            return 0;
        }
        int[][] result = new int[arr.length][arr[0].length];
        int max = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                if (arr[i][j] == 0) {
                    continue;
                }
                //first row / column can only hold a 1x1 square
                result[i][j] = (i == 0 || j == 0)
                        ? 1
                        : 1 + min(result[i - 1][j], result[i - 1][j - 1], result[i][j - 1]);
                max = Math.max(max, result[i][j]);
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[][] arr = {{0, 1, 1, 0, 1}, {1, 1, 1, 0, 0}, {1, 1, 1, 1, 0}, {1, 1, 1, 0, 1}};
        MaximumSizeSubMatrix mssm = new MaximumSizeSubMatrix();
        System.out.println(mssm.maxSize(arr));
    }
}
