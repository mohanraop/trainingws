package com.interview.dynamic;

import java.util.HashSet;
import java.util.Set;

/**
 * Date 01/07/2016
 * @author mohan rao
 *
 * Given an expression with +, -, * and / operators. Tell if expression can evaluate to given result with different
 * parenthesis combination. Operands are single digits, e.g "2*3-1".
 * e.g expresson is 2*3-1 and result is 4, function should return true since 2*(3-1) evaluate to 4.
 *
 * T[i][j] holds every value operands i..j can evaluate to; it is built by splitting at every operator k.
 *
 * Time complexity is O(n^3 * V^2) where V is the number of distinct values per range (exponential in the worst case)
 * Space complexity is O(n^2 * V)
 */
public class ExpressionEvaluation {

    public boolean evaluate(char[] expression, int result) {
        if (expression.length == 0) {
            return false;
        }
        int[] operands = new int[expression.length / 2 + 1];
        char[] operators = new char[expression.length / 2];

        int index1 = 0;
        int index2 = 0;
        operands[index1++] = expression[0] - '0';
        for (int i = 1; i < expression.length; i += 2) {
            operators[index2++] = expression[i];
            operands[index1++] = expression[i + 1] - '0';
        }

        Holder[][] T = new Holder[operands.length][operands.length];

        for (int i = 0; i < T.length; i++) {
            for (int j = 0; j < T.length; j++) {
                T[i][j] = new Holder();
            }
        }

        for (int i = 0; i < operands.length; i++) {
            T[i][i].add(operands[i]);
        }

        for (int l = 2; l <= T.length; l++) {
            for (int i = 0; i <= T.length - l; i++) {
                int j = i + l - 1;
                for (int k = i; k < j; k++) {
                    for (int x : T[i][k].values()) {
                        for (int y : T[k + 1][j].values()) {
                            if (operators[k] == '/' && y == 0) {
                                continue;
                            }
                            T[i][j].add(operate(operators[k], x, y));
                        }
                    }
                }
            }
        }

        return T[0][T.length - 1].values().contains(result);
    }

    private int operate(char operator, int x, int y) {
        return switch (operator) {
            case '+' -> x + y;
            case '-' -> x - y;
            case '*' -> x * y;
            case '/' -> x / y;
            default -> throw new IllegalArgumentException("Unknown operator " + operator);
        };
    }

    static class Holder {
        private final Set<Integer> valueHolder = new HashSet<>();

        void add(Integer value) {
            valueHolder.add(value);
        }

        Set<Integer> values() {
            return valueHolder;
        }
    }

    public static void main(String[] args) {
        ExpressionEvaluation ee = new ExpressionEvaluation();
        System.out.println(ee.evaluate("9*3+1/7".toCharArray(), 0));
        System.out.println(ee.evaluate("2*3-1".toCharArray(), 4));
    }
}
