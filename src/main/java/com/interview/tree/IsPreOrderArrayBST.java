package com.interview.tree;

import java.util.Deque;
import java.util.ArrayDeque;

/**
 * Check if given pre array sequence will create a binary search tree or not.
 *
 * Idea is to keep minimal acceptable value. Any element in pre array should never be less
 * than minimal acceptable value. Values are popped from stack till they are less than pre[i]
 * Last popped value becomes new minimally acceptable vaue.
 *
 * It does not work for duplicates
 *
 * Time complexity - O(n)
 * https://leetcode.com/problems/verify-preorder-sequence-in-binary-search-tree/
 * Reference - http://www.geeksforgeeks.org/check-if-a-given-array-can-represent-preorder-traversal-of-binary-search-tree/
 */
public class IsPreOrderArrayBST {

    public boolean verifyPreorder(int[] pre) {
        if (pre.length == 0) {
            return true;
        }
        Deque<Integer> deque = new ArrayDeque<>();
        int minAcceptable = Integer.MIN_VALUE;
        deque.addFirst(pre[0]);
        for(int i = 1; i < pre.length; i++) {
            if(pre[i] < minAcceptable) {
                return false;
            }
            while(!deque.isEmpty() && deque.peekFirst() < pre[i]) {
                minAcceptable = deque.pollFirst();
            }
            deque.addFirst(pre[i]);
        }
        return true;
    }

    /**
     * Same idea as {@link #verifyPreorder(int[])} but uses the prefix of the input array itself as
     * the stack, so it needs O(1) extra space. NOTE: it overwrites the contents of the array.
     */
    public boolean verifyPreorderConstantSpace(int[] preorder) {
        int min = Integer.MIN_VALUE;
        int top = -1;
        for (int value : preorder) {
            if (value < min) {
                return false;
            }
            while (top >= 0 && preorder[top] < value) {
                min = preorder[top--];
            }
            preorder[++top] = value;
        }
        return true;
    }

    public static void main(String[] args) {
        IsPreOrderArrayBST isb = new IsPreOrderArrayBST();
        int[] input = {10, 3, -1, 4, 13, 11, 12, 10};
        System.out.println(isb.verifyPreorder(input));
        System.out.println(isb.verifyPreorderConstantSpace(input.clone()));
        int[] invalid = {10, 5, 7, 20, 8};
        System.out.println(isb.verifyPreorder(invalid));
        System.out.println(isb.verifyPreorderConstantSpace(invalid.clone()));
    }
}
