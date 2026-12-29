package com.interview.tree;

/**
 * Given a non-empty binary search tree and a target value, find the value in the BST that is closest to the target.
 * https://leetcode.com/problems/closest-binary-search-tree-value/
 */
public class ClosestValueBinaryTree {

    /**
     * Walks down a single root-to-leaf path, keeping the closest value seen. Time O(h), space O(1).
     */
    public int closestValue(Node root, double target) {
        int result = root.data;
        while (root != null) {
            if (Math.abs(root.data - target) < Math.abs(result - target)) {
                result = root.data;
            }
            if (target == root.data) {
                return root.data;
            }
            root = target < root.data ? root.left : root.right;
        }
        return result;
    }
}
