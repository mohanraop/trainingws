package com.interview.tree;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Date 10/06/2016
 * @author mohan rao
 *
 * Given a binary tree, flatten it to a linked list in-place in preorder traversal.
 *
 * flatten uses an explicit stack: time O(n), space O(h).
 * flatten1 is the recursive version: time O(n^2) worst case (walking to the tail of the flattened
 * left subtree), space O(h).
 *
 * https://leetcode.com/problems/flatten-binary-tree-to-linked-list/
 */
public class FlattenLinkListToBinaryTreePreorder {
    public void flatten(Node root) {
        if (root == null) {
            return;
        }
        Deque<Node> stack = new ArrayDeque<>();
        stack.push(root);
        Node prev = null;
        while (!stack.isEmpty()) {
            Node node = stack.pop();
            if (prev != null) {
                prev.right = node;
            }
            prev = node;
            if (node.right != null) {
                stack.push(node.right);
            }
            if (node.left != null) {
                stack.push(node.left);
            }
            node.left = null;
            node.right = null;
        }
    }

    public void flatten1(Node root) {
        if (root == null) {
            return;
        }
        flatten1(root.left);
        flatten1(root.right);
        Node left = root.left;
        Node right = root.right;
        root.left = null;
        root.right = left;
        while (root.right != null) {
            root = root.right;
        }
        root.right = right;
    }
}
