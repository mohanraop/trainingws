package com.interview.linklist;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * Converts a linked list holding a complete binary tree in level order into a linked tree representation
 * ({@code before} = left child, {@code next} = right child) using a BFS queue of parents.
 *
 * Time complexity O(n), space complexity O(n) for the queue.
 *
 * http://www.geeksforgeeks.org/given-linked-list-representation-of-complete-tree-convert-it-to-linked-representation/
 * Test cases
 * Zero, One, two or more nodes in link list
 */
public class LinkListToCompleteBinaryTree {

    public void convert(Node head) {
        if (head == null) {
            return;
        }
        Queue<Node> queue = new ArrayDeque<>();
        Node current = head.next;
        head.next = null;
        queue.add(head);
        while (current != null) {
            Node parent = queue.poll();
            Node left = current;
            Node right = left.next;
            current = right == null ? null : right.next;

            left.next = null;
            parent.before = left;
            queue.add(left);
            if (right != null) {
                right.next = null;
                parent.next = right;
                queue.add(right);
            }
        }
    }

    public void inorder(Node head) {
        if (head == null) {
            return;
        }
        inorder(head.before);
        System.out.print(head.data + " ");
        inorder(head.next);
    }

    public static void main(String[] args) {
        LinkList ll = new LinkList();
        Node head = null;
        for (int value : new int[]{10, 12, 15, 25, 30, 36, 40, 45}) {
            head = ll.addNode(value, head);
        }
        LinkListToCompleteBinaryTree llct = new LinkListToCompleteBinaryTree();
        llct.convert(head);
        llct.inorder(head);
        System.out.println();
    }
}
