package com.interview.recursion;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Bracket problems:
 * - recursive check that a string of '(' and ')' is balanced,
 * - generate all balanced strings of n pairs of parentheses (backtracking, O(Catalan(n) * n)),
 * - stack based check for mixed (), [] and {} brackets; other characters are ignored. O(n) time and space.
 */
public class Bracketology {

    public boolean matchBracket(char[] str, int openCount, int pos) {
        if (str.length == pos) {
            return openCount == 0;
        }
        if (str[pos] == '(') {
            openCount++;
        } else if (str[pos] == ')') {
            openCount--;
        }
        if (openCount < 0) {
            return false;
        }
        return matchBracket(str, openCount, pos + 1);
    }

    public void bracketPermutation(char[] result, int n, int pos, int openCount, int closeCount) {
        if (pos == 2 * n) {
            System.out.println(new String(result));
            return;
        }
        if (openCount < n) {
            result[pos] = '(';
            bracketPermutation(result, n, pos + 1, openCount + 1, closeCount);
        }
        if (closeCount < openCount) {
            result[pos] = ')';
            bracketPermutation(result, n, pos + 1, openCount, closeCount + 1);
        }
    }

    public boolean matchBracket(char[] brackets) {
        Deque<Character> stack = new ArrayDeque<>();
        for (char ch : brackets) {
            switch (ch) {
                case '(', '[', '{' -> stack.push(ch);
                case ')', ']', '}' -> {
                    if (stack.isEmpty() || stack.pop() != getOpeningCharacter(ch)) {
                        return false;
                    }
                }
                default -> {
                    // not a bracket, ignore
                }
            }
        }
        return stack.isEmpty();
    }

    private char getOpeningCharacter(char ch) {
        return switch (ch) {
            case ')' -> '(';
            case ']' -> '[';
            case '}' -> '{';
            default -> throw new IllegalArgumentException("Not a closing bracket: " + ch);
        };
    }

    public static void main(String[] args) {
        Bracketology matcher = new Bracketology();
        System.out.println(matcher.matchBracket("(())())".toCharArray(), 0, 0));
        int n = 3;
        matcher.bracketPermutation(new char[n * 2], n, 0, 0, 0);
        System.out.println(matcher.matchBracket("[({()}{}[])]".toCharArray()));
        System.out.println(matcher.matchBracket("[(a+b)*c]".toCharArray()));
        System.out.println(matcher.matchBracket("[(])".toCharArray()));
    }
}
