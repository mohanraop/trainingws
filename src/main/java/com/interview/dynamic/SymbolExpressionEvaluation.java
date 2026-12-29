package com.interview.dynamic;

import java.util.Map;

/**
 * Date 01/06/2016
 * @author mohan rao
 * Let there be a binary operation for symbols (e.g a, b, c) and result of these binary operation given in a table.
 * Given an expression of these symbols and a final result, tell if this expression can be parenthesize in certain
 * way to produce the final result.
 *
 * T[i][j][s] is true if expression[i..j] can be parenthesized to evaluate to the symbol with index s.
 *
 * Time complexity is O(n^3 * s^2) for n symbols in the expression and s distinct symbols
 * Space complexity is O(n^2 * s)
 */
public class SymbolExpressionEvaluation {

    /**
     * @param input      input[x][y] is the result of symbol with index x operated with symbol with index y
     * @param index      maps each symbol to its row/column index in input
     * @param expression the symbols to combine
     * @param result     the symbol we want the whole expression to evaluate to
     */
    public boolean evaluateExpression(char[][] input, Map<Character, Integer> index, char[] expression, char result) {
        int n = expression.length;
        Integer resultIndex = index.get(result);
        if (n == 0 || resultIndex == null) {
            return false;
        }
        int symbols = input.length;
        boolean[][][] T = new boolean[n][n][symbols];

        for (int i = 0; i < n; i++) {
            T[i][i][index.get(expression[i])] = true;
        }

        for (int l = 2; l <= n; l++) {
            for (int i = 0; i <= n - l; i++) {
                int j = i + l - 1;
                for (int k = i; k < j; k++) {
                    for (int x = 0; x < symbols; x++) {
                        if (!T[i][k][x]) {
                            continue;
                        }
                        for (int y = 0; y < symbols; y++) {
                            if (T[k + 1][j][y]) {
                                T[i][j][index.get(input[x][y])] = true;
                            }
                        }
                    }
                }
            }
        }

        return T[0][n - 1][resultIndex];
    }

    public static void main(String[] args) {
        Map<Character, Integer> index = Map.of('a', 0, 'b', 1, 'c', 2);

        char[][] input = {{'b', 'b', 'a'}, {'c', 'b', 'a'}, {'a', 'c', 'c'}};
        SymbolExpressionEvaluation sbe = new SymbolExpressionEvaluation();
        System.out.println(sbe.evaluateExpression(input, index, "bbbbac".toCharArray(), 'a'));
    }
}
