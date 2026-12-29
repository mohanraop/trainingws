package com.interview.recursion;

import java.util.Arrays;

/**
 * Given a string of 'x' (operand) and '*' (binary operator), find the minimum number of edits (delete a
 * character, or change x to * or * to x) needed to make it a valid reverse polish notation expression,
 * i.e. one which leaves exactly one operand on the stack.
 *
 * Recursion over (position, operands currently on the stack), memoized.
 * Time complexity O(n^2), space complexity O(n^2).
 *
 * http://www.careercup.com/question?id=5762415492857856
 */
public class MinimumEditForReversePolishNotation {

    private static final int INF = Integer.MAX_VALUE;

    public int minimum(char[] input) {
        int[][] memo = new int[input.length + 1][input.length + 2];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        return minimum(input, 0, 0, memo);
    }

    private int minimum(char[] input, int pos, int countXs, int[][] memo) {
        if (pos == input.length) {
            // we should always be left with 1 x otherwise notation is incomplete
            return countXs > 1 ? INF : 0;
        }
        if (memo[pos][countXs] != -1) {
            return memo[pos][countXs];
        }
        int result;
        // If input is x we can keep it, delete it or convert it to *. So we try all those options below.
        // If input is * we can take 2 xs and convert them to one x. If we don't have
        // 2 xs then we can either delete this * or convert it to x.
        // Adding anything does not make sense since deleting achieves the same thing
        // unless the cost of adding is different from deleting.
        if (input[pos] == 'x') {
            int keep = minimum(input, pos + 1, countXs + 1, memo);
            int toStar = countXs > 1 ? plusOne(minimum(input, pos + 1, countXs - 1, memo)) : INF;
            int delete = plusOne(minimum(input, pos + 1, countXs, memo));
            result = Math.min(Math.min(keep, toStar), delete);
        } else if (countXs >= 2) {
            result = minimum(input, pos + 1, countXs - 1, memo);
        } else {
            int delete = plusOne(minimum(input, pos + 1, countXs, memo));
            int toX = plusOne(minimum(input, pos + 1, countXs + 1, memo));
            result = Math.min(delete, toX);
        }
        memo[pos][countXs] = result;
        return result;
    }

    private static int plusOne(int value) {
        return value == INF ? INF : value + 1;
    }

    public static void main(String[] args) {
        MinimumEditForReversePolishNotation mef = new MinimumEditForReversePolishNotation();
        System.out.println(mef.minimum("xxxx*x*x*".toCharArray()));
    }
}
