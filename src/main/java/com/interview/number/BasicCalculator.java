package com.interview.number;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Date 10/11/2016
 * @author mohan rao
 *
 * Implement a basic calculator to evaluate a simple expression string.
 * The expression string contains only non-negative integers, +, -, *, / operators and empty spaces.
 * The integer division should truncate toward zero.
 *
 * Time complexity O(n)
 * Space complexity (n)
 *
 * https://leetcode.com/problems/basic-calculator-ii/
 */
public class BasicCalculator {
    public int calculate(String s) {
        Deque<Integer> operand = new ArrayDeque<>();
        int current = 0;
        char prevOperator = '+';
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isDigit(ch)) {
                current = current * 10 + ch - '0';
            }
            //if its not a digit or space then go in this block.
            //also if it is last character then go in this block and finish up last operation.
            if (i == s.length() - 1 || (ch != ' ' && !Character.isDigit(ch))) {
                // + and - are deferred by pushing the signed operand, * and / are applied immediately
                switch (prevOperator) {
                    case '+' -> operand.push(current);
                    case '-' -> operand.push(-current);
                    case '*' -> operand.push(operand.pop() * current);
                    case '/' -> operand.push(operand.pop() / current);
                    default -> throw new IllegalArgumentException("Unknown operator " + prevOperator);
                }
                prevOperator = ch;
                current = 0;
            }
        }
        int result = 0;
        for (int value : operand) {
            result += value;
        }
        return result;
    }
}
