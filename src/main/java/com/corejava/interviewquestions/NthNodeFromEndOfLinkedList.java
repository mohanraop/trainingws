package com.corejava.interviewquestions;

import com.corejava.ds.LinkedList;
import com.corejava.ds.Node;

/**
 * Find / remove the n-th node from the end of a singly linked list in one pass with two pointers
 * kept n nodes apart. O(L) time, O(1) space.
 */
public class NthNodeFromEndOfLinkedList {
    public static void main(String[] args) {
        demo(LinkedList.constructLinkedList(), 2); // 1..9 -> removes 8
        demo(LinkedList.constructLinkedList(), 9); // removes head 1
        demo(LinkedList.constructLinkedList(), 5); // removes 5
        System.out.println("2 node from last is " + getNthFromLast(LinkedList.constructLinkedList(), 2)); // 8

        demo(new Node(1), 1);                      // empty result

        Node two = new Node(1);
        LinkedList.addVal(two, 2);
        demo(two, 1);                              // 1

        two = new Node(1);
        LinkedList.addVal(two, 2);
        demo(two, 2);                              // 2
    }

    private static void demo(Node head, int n) {
        System.out.println("Input : ");
        LinkedList.printList(head);
        System.out.println("removeNthFromEnd : " + n);
        System.out.println("Result : ");
        LinkedList.printList(removeNthFromEnd(head, n));
    }

    /** Value of the n-th node from the end (1-based), or -1 if the list has fewer than n nodes or n < 1. */
    static int getNthFromLast(Node head, int n) {
        if (n < 1) {
            return -1;
        }
        Node fast = head;
        for (int i = 0; i < n; i++) {
            if (fast == null) {
                return -1;
            }
            fast = fast.right;
        }
        Node slow = head;
        while (fast != null) {
            fast = fast.right;
            slow = slow.right;
        }
        return slow.val;
    }

    /** Removes the n-th node from the end (1-based) and returns the new head; out-of-range n leaves the list unchanged. */
    public static Node removeNthFromEnd(Node head, int n) {
        if (n < 1) {
            return head;
        }
        Node dummy = new Node(0);
        dummy.right = head;
        Node fast = dummy;
        for (int i = 0; i < n; i++) {
            if (fast.right == null) {
                return head; // fewer than n nodes
            }
            fast = fast.right;
        }
        Node slow = dummy; // stops just before the node to delete
        while (fast.right != null) {
            fast = fast.right;
            slow = slow.right;
        }
        slow.right = slow.right.right;
        return dummy.right;
    }
}
