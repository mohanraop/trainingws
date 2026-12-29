package com.interview.dynamic;

/**
 * Matrix chain multiplication: matrix i has dimensions arr[i] x arr[i+1]. Find the minimum number of
 * scalar multiplications needed to multiply the whole chain.
 * <p>
 * temp[i][j] is the min cost of multiplying the matrices between dimension indices i and j,
 * trying every split point k. Time O(n^3), space O(n^2).
 * <p>
 * http://www.geeksforgeeks.org/dynamic-programming-set-8-matrix-chain-multiplication/
 */
public class MatrixMultiplicationCost {

    public int findCost(int[] arr) {
        if (arr.length < 3) {
            return 0; //zero or one matrix needs no multiplication
        }
        int[][] temp = new int[arr.length][arr.length];
        for (int l = 2; l < arr.length; l++) {
            for (int i = 0; i < arr.length - l; i++) {
                int j = i + l;
                temp[i][j] = Integer.MAX_VALUE;
                for (int k = i + 1; k < j; k++) {
                    int q = temp[i][k] + temp[k][j] + arr[i] * arr[k] * arr[j];
                    temp[i][j] = Math.min(temp[i][j], q);
                }
            }
        }
        return temp[0][arr.length - 1];
    }

    public static void main(String[] args) {
        MatrixMultiplicationCost mmc = new MatrixMultiplicationCost();
        int[] arr = {4, 2, 3, 5, 3};
        System.out.println(mmc.findCost(arr));
    }
}
