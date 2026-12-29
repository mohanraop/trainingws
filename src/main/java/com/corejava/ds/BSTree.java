package com.corejava.ds;

import java.util.ArrayDeque;
import java.util.Deque;

/** Binary search tree of Integers (duplicates go right) with traversals, views, height and the sum-tree check. */
class BSTree {
    Node rn;

    public void inOrder() {
        inOrder(rn);
        System.out.println();
    }

    private void inOrder(Node node) {
        if (node == null) {
            return;
        }
        inOrder(node.left);
        System.out.printf("%s ", node.val);
        inOrder(node.right);
    }

    /** Prints the last node of every level (what you see looking from the right). O(n). */
    public void displayRightView() {
        displayView(rn, 0, new int[]{0}, true);
    }

    /** Prints the first node of every level (what you see looking from the left). O(n). */
    public void displayLeftView() {
        displayView(rn, 0, new int[]{0}, false);
    }

    // Pre-order DFS visiting the preferred side first; the first node reached at a new depth is visible.
    private void displayView(Node node, int level, int[] maxLevelPrinted, boolean rightFirst) {
        if (node == null) {
            return;
        }
        if (level == maxLevelPrinted[0]) {
            System.out.println(node.val);
            maxLevelPrinted[0]++;
        }
        displayView(rightFirst ? node.right : node.left, level + 1, maxLevelPrinted, rightFirst);
        displayView(rightFirst ? node.left : node.right, level + 1, maxLevelPrinted, rightFirst);
    }

    /** Pre-order print. */
    public void displayTree() {
        displayTree(rn);
    }

    private void displayTree(Node node) {
        if (node == null) {
            return;
        }
        System.out.println(node.val);
        displayTree(node.left);
        displayTree(node.right);
    }

    public void addVal(Integer val) {
        if (rn == null) {
            rn = new Node(val);
            return;
        }
        Node n = rn;
        while (true) {
            if (n.val > val) {
                if (n.left == null) {
                    n.left = new Node(val);
                    return;
                }
                n = n.left;
            } else {
                if (n.right == null) {
                    n.right = new Node(val);
                    return;
                }
                n = n.right;
            }
        }
    }

    /** Number of nodes on the longest root-to-leaf path (0 for an empty tree). */
    public int heightOftTree() {
        return heightOftTree(rn);
    }

    private int heightOftTree(Node node) {
        if (node == null) {
            return 0;
        }
        return 1 + Math.max(heightOftTree(node.left), heightOftTree(node.right));
    }

    /** A sum tree is one where every non-leaf node equals the sum of the nodes in its left and right subtrees. */
    public void sumTree() {
        System.out.println(isSumTree(rn) ? "This tree is a sum tree" : "This tree is not a sum tree");
    }

    private static boolean isLeafNode(Node n) {
        return n != null && n.left == null && n.right == null;
    }

    // O(n): once a child subtree is known to be a sum tree, its total is child.val (leaf) or 2 * child.val.
    private boolean isSumTree(Node node) {
        if (node == null || isLeafNode(node)) {
            return true;
        }
        if (!isSumTree(node.left) || !isSumTree(node.right)) {
            return false;
        }
        return node.val == subtreeSum(node.left) + subtreeSum(node.right);
    }

    private static int subtreeSum(Node sumTreeRoot) {
        if (sumTreeRoot == null) {
            return 0;
        }
        return isLeafNode(sumTreeRoot) ? sumTreeRoot.val : 2 * sumTreeRoot.val;
    }

    /** Two-stack iterative post-order: the reverse of a (root, left, right)-pushed pre-order. */
    public void postorderIterative() {
        if (rn == null) {
            return;
        }
        Deque<Node> stack = new ArrayDeque<>();
        Deque<Integer> out = new ArrayDeque<>();
        stack.push(rn);
        while (!stack.isEmpty()) {
            Node curr = stack.pop();
            out.push(curr.val);
            if (curr.left != null) {
                stack.push(curr.left);
            }
            if (curr.right != null) {
                stack.push(curr.right);
            }
        }
        StringBuilder sb = new StringBuilder();
        while (!out.isEmpty()) {
            sb.append(out.pop()).append(' ');
        }
        System.out.println(sb);
    }
}
