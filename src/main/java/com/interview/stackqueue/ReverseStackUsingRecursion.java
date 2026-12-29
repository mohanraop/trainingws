package com.interview.stackqueue;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Reverse a stack using only recursion (no extra data structure): pop the top, reverse the rest, then insert
 * the popped element at the bottom (itself recursively). O(n^2) time, O(n) recursion depth.
 * http://www.geeksforgeeks.org/reverse-a-stack-using-recursion/
 */
public class ReverseStackUsingRecursion {

    public void reverse(Deque<Integer> stack) {
        if (stack.isEmpty()) {
            return;
        }
        int temp = stack.pollFirst();
        reverse(stack);
        pushAtBottom(stack, temp);
    }

    private void pushAtBottom(Deque<Integer> stack, int data) {
        if (stack.isEmpty()) {
            stack.offerFirst(data);
            return;
        }
        int temp = stack.pollFirst();
        pushAtBottom(stack, data);
        stack.offerFirst(temp);
    }

    public static void main(String[] args) {
        Deque<Integer> stack = new ArrayDeque<>();
        for (int i = 1; i <= 6; i++) {
            stack.push(i);
        }
        System.out.println(stack);
        new ReverseStackUsingRecursion().reverse(stack);
        System.out.println(stack);
    }
}
