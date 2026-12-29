package com.corejava.interviewquestions;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * LeetCode 1021: remove the outermost parentheses of every primitive group in a valid parentheses string,
 * e.g. "(()())(())" -> "()()()". A character is kept unless it opens or closes depth 1. O(n) time.
 */
public class RemoveOutermostParentheses {

    /** Tracks depth with an explicit stack. */
    public String removeParenthesesStack(String input) {
        StringBuilder result = new StringBuilder();
        Deque<Character> parentheses = new ArrayDeque<>();
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c == '(') {
                if (!parentheses.isEmpty()) { // not the outermost opener
                    result.append(c);
                }
                parentheses.push(c);
            } else {
                parentheses.pop();
                if (!parentheses.isEmpty()) { // not the outermost closer
                    result.append(c);
                }
            }
        }
        return result.toString();
    }

    /** Same idea with an int depth counter: O(1) extra space. */
    public String removeParentheses(String input) {
        StringBuilder result = new StringBuilder();
        int depth = 0;
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            if (c == '(') {
                if (depth++ > 0) {
                    result.append(c);
                }
            } else if (--depth > 0) {
                result.append(c);
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        RemoveOutermostParentheses r = new RemoveOutermostParentheses();
        for (String s : new String[]{"(()())(())", "(()())(())(()(()))", "()()"}) {
            // expected: ()()(), ()()()()(()), ""
            System.out.println(s + " -> " + r.removeParenthesesStack(s) + " | " + r.removeParentheses(s));
        }
    }
}
