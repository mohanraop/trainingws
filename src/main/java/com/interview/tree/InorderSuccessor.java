package com.interview.tree;

/**
 * Date 03/27/2016
 * @author mohan rao
 *
 * Given a binary search tree and a node in it, find the in-order successor of that node in the BST.
 *
 * If p has a right subtree the successor is its leftmost node, otherwise it is the deepest
 * ancestor for which p lies in the left subtree.
 *
 * Time complexity O(h)
 * Space complexity O(1)
 *
 * https://leetcode.com/problems/inorder-successor-in-bst/
 */
public class InorderSuccessor {
    public Node inorderSuccessor(Node root, Node p) {
        if (p.right != null) {
            p = p.right;
            while (p.left != null) {
                p = p.left;
            }
            return p;
        } else {
            return succ(root, p.data);
        }
    }

    private Node succ(Node root, int data) {
        Node successor = null;
        while (root != null && root.data != data) {
            if (root.data < data) {
                root = root.right;
            } else {
                successor = root;
                root = root.left;
            }
        }
        return successor;
    }
}
