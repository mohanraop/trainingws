package com.corejava.ds;

/** Helpers for a singly linked list of {@link Node}s chained through {@code right}. */
public class LinkedList {

    /** Builds 1 -> 2 -> ... -> 9. */
    public static Node constructLinkedList() {
        Node head = new Node(1);
        Node tail = head;
        for (int v = 2; v <= 9; v++) {
            tail.right = new Node(v);
            tail = tail.right;
        }
        return head;
    }

    public static void printList(Node head) {
        StringBuilder sb = new StringBuilder();
        for (Node n = head; n != null; n = n.right) {
            sb.append(n.val);
            if (n.right != null) {
                sb.append(" -> ");
            }
        }
        System.out.println(sb);
    }

    /** Appends {@code val} at the end of the (non-null) list. O(n). */
    public static void addVal(Node head, int val) {
        Node n = head;
        while (n.right != null) {
            n = n.right;
        }
        n.right = new Node(val);
    }
}
