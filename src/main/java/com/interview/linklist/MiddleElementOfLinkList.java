package com.interview.linklist;

import java.util.NoSuchElementException;

/**
 * Find the middle element of a linked list using the slow/fast two pointer approach.
 * For an even number of nodes the first of the two middle nodes is returned.
 * Time complexity O(n), space complexity O(1).
 *
 * Test cases
 * 0,1,2,3,4 and so on nodes
 * @author tusrao
 */
public class MiddleElementOfLinkList {

    public int middle(Node head) {
        if (head == null) {
            throw new NoSuchElementException("Empty list has no middle element");
        }
        Node slow = head;
        Node fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow.data;
    }

    public static void main(String[] args) {
        MiddleElementOfLinkList mle = new MiddleElementOfLinkList();
        LinkList ll = new LinkList();
        Node head = null;
        for (int i = 1; i <= 5; i++) {
            head = ll.addNode(i, head);
            System.out.println(mle.middle(head));
        }
    }
}
