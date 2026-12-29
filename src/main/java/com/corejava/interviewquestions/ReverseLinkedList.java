package com.corejava.interviewquestions;

import com.corejava.ds.LinkedList;
import com.corejava.ds.Node;

/** Iterative in-place reversal of a singly linked list. O(n) time, O(1) space. */
public class ReverseLinkedList {
    public static void main(String[] args) {
        Node head = LinkedList.constructLinkedList(); // 1->2->...->9
        LinkedList.printList(head);
        head = reverseList(head);
        LinkedList.printList(head);
    }

    public static Node reverseList(Node head) {
        Node reversed = null;
        while (head != null) {
            Node next = head.right;
            head.right = reversed;
            reversed = head;
            head = next;
        }
        return reversed;
    }
}
