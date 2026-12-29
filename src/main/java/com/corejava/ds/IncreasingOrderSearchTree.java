package com.corejava.ds;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Re-links a BST in place so every node has no left child and the right pointers follow in-order
 * (LeetCode 897). Recursive and explicit-stack versions; both O(n) time, O(h) extra space.
 */
public class IncreasingOrderSearchTree {
    private Node prev;
    private Node head;

    public Node recursive(Node root) {
        prev = null;
        head = null;
        link(root);
        return head;
    }

    private void link(Node node) {
        if (node == null) {
            return;
        }
        link(node.left);
        node.left = null;
        if (prev == null) {
            head = node;
        } else {
            prev.right = node;
        }
        prev = node;
        link(node.right);
    }

    public Node stack(Node root) {
        Deque<Node> st = new ArrayDeque<>();
        Node newHead = null;
        Node last = null;
        Node curr = root;
        while (curr != null || !st.isEmpty()) {
            while (curr != null) {
                st.push(curr);
                curr = curr.left;
            }
            curr = st.pop();
            curr.left = null;
            if (last == null) {
                newHead = curr;
            } else {
                last.right = curr;
            }
            last = curr;
            curr = curr.right; // read before it is overwritten by the next link
        }
        return newHead;
    }

    private static Node sample() {
        Node root = new Node(5);
        root.left = new Node(3);
        root.right = new Node(6);
        root.left.left = new Node(2);
        root.left.right = new Node(4);
        root.left.left.left = new Node(1);
        root.right.right = new Node(8);
        root.right.right.left = new Node(7);
        root.right.right.right = new Node(9);
        return root;
    }

    public static void main(String[] args) {
        IncreasingOrderSearchTree t = new IncreasingOrderSearchTree();
        LinkedList.printList(t.recursive(sample()));
        LinkedList.printList(t.stack(sample()));
    }
}
