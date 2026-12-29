package com.interview.recursion;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Computes the results of all possible ways to parenthesize an expression of non-negative integers and
 * +, - and * operators. Divide and conquer: split at every operator, solve both sides recursively and
 * combine every pair of results. Sub results for an operator range are memoized, so each range is solved once.
 *
 * Time complexity O(Catalan(n)) results overall; space complexity O(n^2) memo entries.
 *
 * https://leetcode.com/problems/different-ways-to-add-parentheses/
 */
public class DifferentWaysToAddParentheses {
    public List<Integer> diffWaysToCompute(String str) {
        List<Integer> operands = new ArrayList<>();
        List<Character> operators = new ArrayList<>();
        int prev = -1;
        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (ch == '+' || ch == '-' || ch == '*') {
                operands.add(Integer.parseInt(str.substring(prev + 1, i).trim()));
                operators.add(ch);
                prev = i;
            }
        }
        operands.add(Integer.parseInt(str.substring(prev + 1).trim()));
        return diffWaysToComputeUtil(operands, operators, 0, operators.size() - 1, new HashMap<>());
    }

    /**
     * All values of the sub expression using operators[start..end], i.e. operands[start..end + 1].
     */
    private List<Integer> diffWaysToComputeUtil(List<Integer> operands, List<Character> operators, int start, int end,
                                                Map<Long, List<Integer>> memo) {
        if (start > end) {
            return List.of(operands.get(start));
        }
        long key = ((long) start << 32) | end;
        List<Integer> cached = memo.get(key);
        if (cached != null) {
            return cached;
        }
        List<Integer> result = new ArrayList<>();
        for (int i = start; i <= end; i++) {
            List<Integer> leftResult = diffWaysToComputeUtil(operands, operators, start, i - 1, memo);
            List<Integer> rightResult = diffWaysToComputeUtil(operands, operators, i + 1, end, memo);
            for (int left : leftResult) {
                for (int right : rightResult) {
                    result.add(operate(left, right, operators.get(i)));
                }
            }
        }
        memo.put(key, result);
        return result;
    }

    private int operate(int val1, int val2, char op) {
        return switch (op) {
            case '+' -> val1 + val2;
            case '-' -> val1 - val2;
            case '*' -> val1 * val2;
            default -> throw new IllegalArgumentException("Unknown operator " + op);
        };
    }

    public static void main(String[] args) {
        DifferentWaysToAddParentheses df = new DifferentWaysToAddParentheses();
        List<Integer> result = df.diffWaysToCompute("2*3-4*5");
        result.forEach(System.out::println);
    }
}
