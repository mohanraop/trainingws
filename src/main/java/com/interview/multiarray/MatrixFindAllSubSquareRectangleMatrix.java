package com.interview.multiarray;

/**
 * Iterate through matrix and get all subsquare and subrectangle matrix and print their sum.
 *
 * A 2D prefix-sum table (prefix[i][j] = sum of input[0..i-1][0..j-1]) gives each sub-matrix sum in O(1),
 * so the work is proportional to the number of sub-matrices: O(n^3) squares / O(n^2 m^2) rectangles,
 * instead of an extra O(area) per sub-matrix.
 */
public class MatrixFindAllSubSquareRectangleMatrix {

    public void printSumOfAllSquareMatrix(int[][] input) {
        long[][] prefix = prefixSums(input);
        int rows = input.length;
        int cols = rows == 0 ? 0 : input[0].length;
        for (int len = 1; len <= Math.min(rows, cols); len++) {
            for (int i = 0; i + len <= rows; i++) {
                for (int j = 0; j + len <= cols; j++) {
                    long sum = sum(prefix, i, j, i + len - 1, j + len - 1);
                    System.out.println("Start " + i + " " + j + " Length " + len + " sum " + sum);
                }
            }
        }
    }

    public void printSumOfAllRectangleMatrix(int[][] input) {
        long[][] prefix = prefixSums(input);
        int rows = input.length;
        int cols = rows == 0 ? 0 : input[0].length;
        for (int rlen = 1; rlen <= rows; rlen++) {
            for (int clen = 1; clen <= cols; clen++) {
                for (int i = 0; i + rlen <= rows; i++) {
                    for (int j = 0; j + clen <= cols; j++) {
                        int endRow = i + rlen - 1;
                        int endCol = j + clen - 1;
                        long sum = sum(prefix, i, j, endRow, endCol);
                        System.out.println("Start " + i + " " + j + " End " + endRow + " " + endCol + " sum " + sum);
                    }
                }
            }
        }
    }

    private long[][] prefixSums(int[][] input) {
        int rows = input.length;
        int cols = rows == 0 ? 0 : input[0].length;
        long[][] prefix = new long[rows + 1][cols + 1];
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                prefix[i + 1][j + 1] = input[i][j] + prefix[i][j + 1] + prefix[i + 1][j] - prefix[i][j];
            }
        }
        return prefix;
    }

    /** Sum of the sub-matrix with corners (r1, c1) and (r2, c2), inclusive. */
    private long sum(long[][] prefix, int r1, int c1, int r2, int c2) {
        return prefix[r2 + 1][c2 + 1] - prefix[r1][c2 + 1] - prefix[r2 + 1][c1] + prefix[r1][c1];
    }

    public static void main(String[] args) {
        int[][] input = {{1, 2, 3},
                         {4, 5, 6},
                         {7, 8, 9}};
        MatrixFindAllSubSquareRectangleMatrix mal = new MatrixFindAllSubSquareRectangleMatrix();
        mal.printSumOfAllRectangleMatrix(input);
        mal.printSumOfAllSquareMatrix(input);
    }
}
