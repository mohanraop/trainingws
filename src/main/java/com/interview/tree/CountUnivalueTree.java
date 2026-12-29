package com.interview.tree;

/**
 * Date 10/07/2016
 * @author mohan rao
 *
 * Given a binary tree, count the number of uni-value subtrees.
 * A Uni-value subtree means all nodes of the subtree have the same value.
 *
 * https://leetcode.com/problems/count-univalue-subtrees/
 */
public class CountUnivalueTree {
    private int count;

    /**
     * Post-order traversal: a subtree is uni-value if both children subtrees are uni-value and
     * share the root's value. Time O(n), space O(h).
     */
    public int countUnivalSubtrees(Node root) {
        count = 0;
        isUnival(root);
        return count;
    }

    private boolean isUnival(Node root) {
        if (root == null) {
            return true;
        }
        boolean left = isUnival(root.left);
        boolean right = isUnival(root.right);
        if (!left || !right) {
            return false;
        }
        if (root.left != null && root.left.data != root.data) {
            return false;
        }
        if (root.right != null && root.right.data != root.data) {
            return false;
        }
        count++;
        return true;
    }
}
