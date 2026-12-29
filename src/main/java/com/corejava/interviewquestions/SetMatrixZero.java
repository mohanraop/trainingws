package com.corejava.interviewquestions;

import java.util.Arrays;

/*
Problem Statement:
    Given a matrix if an element in the matrix is 0 then you will have to set its entire column and row to 0 and
     then return the matrix.

Examples:

Examples 1:

    Input: matrix=[[1,1,1],[1,0,1],[1,1,1]]

    Output: [[1,0,1],[0,0,0],[1,0,1]]

    Explanation: Since matrix[2][2]=0.Therfore the 2nd column and 2nd row wil be set to 0.

    Input: matrix=[[0,1,2,0],[3,4,5,2],[1,3,1,5]]

    Output:[[0,0,0,0],[0,4,5,0],[0,3,1,0]]

Explanation:Since matrix[0][0]=0 and matrix[0][3]=0. Therefore 1st row, 1st column and 4th column will be set to 0


 */
public class SetMatrixZero {
    public static void main(String[] args) {
        int[][] matrix = {{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        setZeros(matrix);
        int[][] matrix1 = {{0, 1, 2, 0}, {3, 4, 5, 2}, {1, 3, 1, 5}};
        setZeros(matrix1);
    }

    /**
     * First records which rows/columns contain a zero, then clears them, so zeros written in the second
     * phase do not cascade. O(rows * cols) time, O(rows + cols) space.
     */
    public static void setZeros(int[][] matrix) {
        if (matrix.length == 0) {
            return;
        }
        int rowsCount = matrix.length;
        int colsCount = matrix[0].length;
        boolean[] zeroRows = new boolean[rowsCount];
        boolean[] zeroColumns = new boolean[colsCount];
        for (int row = 0; row < rowsCount; row++) {
            for (int column = 0; column < colsCount; column++) {
                if (matrix[row][column] == 0) {
                    zeroRows[row] = true;
                    zeroColumns[column] = true;
                }
            }
        }
        for (int row = 0; row < rowsCount; row++) {
            for (int column = 0; column < colsCount; column++) {
                if (zeroRows[row] || zeroColumns[column]) {
                    matrix[row][column] = 0;
                }
            }
        }
        System.out.println("The Final Matrix is ");
        for (int[] row : matrix) {
            System.out.println(Arrays.toString(row));
        }
    }
}
