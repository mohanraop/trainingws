package com.interview.dynamic;

import java.util.Arrays;

/**
 * Date 07/31/2014
 * @author tusrao
 *
 * Write a program to find maximum sum rectangle in give 2D matrix.
 * Works for all negative matrices as well (the best rectangle is then the largest single element).
 *
 * Solution:
 * Keep temp array with size as number of rows. Start left and right from 0
 * and keep adding values for each row and maintain them in this temp array.
 * Run Kadane's algorithm to find max sum subarray in temp. Now increment right by
 * 1. When right reaches last column reset right to 1 and left to 1.
 *
 * Space complexity of this algorithm is O(row)
 * Time complexity of this algorithm is O(row*col*col)
 *
 * References
 * http://www.geeksforgeeks.org/dynamic-programming-set-27-max-sum-rectangle-in-a-2d-matrix/
 */
public class SubRectangularMatrixWithMaximumSum {

    record Result(int maxSum, int leftBound, int rightBound, int upBound, int lowBound) {
    }

    public Result maxSum(int[][] input) {
        if (input.length == 0 || input[0].length == 0) {
            throw new IllegalArgumentException("matrix must not be empty");
        }
        int rows = input.length;
        int cols = input[0].length;
        int[] temp = new int[rows];
        Result result = null;
        for (int left = 0; left < cols; left++) {
            Arrays.fill(temp, 0);
            for (int right = left; right < cols; right++) {
                for (int i = 0; i < rows; i++) {
                    temp[i] += input[i][right];
                }
                KadaneResult kadaneResult = kadane(temp);
                if (result == null || kadaneResult.maxSum() > result.maxSum()) {
                    result = new Result(kadaneResult.maxSum(), left, right, kadaneResult.start(), kadaneResult.end());
                }
            }
        }
        return result;
    }

    private record KadaneResult(int maxSum, int start, int end) {
    }

    /**
     * Max sum non empty subarray with its bounds.
     */
    private KadaneResult kadane(int[] arr) {
        int max = arr[0];
        int maxStart = 0;
        int maxEnd = 0;
        int currentStart = 0;
        int current = arr[0];
        for (int i = 1; i < arr.length; i++) {
            //start a new subarray at i if the running sum so far would only drag it down
            if (current < 0) {
                current = arr[i];
                currentStart = i;
            } else {
                current += arr[i];
            }
            if (current > max) {
                max = current;
                maxStart = currentStart;
                maxEnd = i;
            }
        }
        return new KadaneResult(max, maxStart, maxEnd);
    }

    public static void main(String[] args) {
        int[][] input = {{2, 1, -3, -4, 5},
                         {0, 6, 3, 4, 1},
                         {2, -2, -1, 4, -5},
                         {-3, 3, 1, 0, 3}};
        SubRectangularMatrixWithMaximumSum saw = new SubRectangularMatrixWithMaximumSum();
        System.out.println(saw.maxSum(input));
        System.out.println(saw.maxSum(new int[][]{{-3, -1}, {-4, -2}}));
    }
}
