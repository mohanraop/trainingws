package com.interview.tree;

/**
 * Date 05/04/2016
 * @author mohan rao
 *
 * Lowest common ancestor in binary search tree.
 *
 * Walk down from the root: the first node whose value lies between p and q is the LCA.
 *
 * Time complexity O(height of tree)
 * Space complexity O(1)
 * 
 * https://leetcode.com/problems/lowest-common-ancestor-of-a-binary-search-tree/
 */
public class LowestCommonAncestoryBinarySearchTree {

    public Node lowestCommonAncestor(Node root, int p, int q) {
        int low = Math.min(p, q);
        int high = Math.max(p, q);
        while (root != null) {
            if (root.data > high) {
                root = root.left;
            } else if (root.data < low) {
                root = root.right;
            } else {
                return root;
            }
        }
        return null;
    }
}
