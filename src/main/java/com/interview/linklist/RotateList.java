package com.interview.linklist;

/**
 * Date 10/10/2016
 * @author mohan rao
 * Given a list, rotate the list to the right by k places, where k is non-negative.
 *
 * Two pointers: move fast k steps ahead (k reduced modulo the length if it is larger than the list),
 * then move both until fast is at the tail; slow is then just before the new head.
 *
 * Time complexity O(n), space complexity O(1)
 *
 * https://leetcode.com/problems/rotate-list/
 */
public class RotateList {
    public Node rotateRight(Node head, int k) {
        if (k < 0) {
            throw new IllegalArgumentException("k must be non-negative");
        }
        if (head == null || k == 0) {
            return head;
        }
        Node fast = head;
        int i = 0;
        while (i < k && fast != null) {
            fast = fast.next;
            i++;
        }
        if (fast == null) {
            // list has exactly i nodes and k >= i
            return k % i == 0 ? head : rotateRight(head, k % i);
        }
        Node slow = head;
        while (fast.next != null) {
            fast = fast.next;
            slow = slow.next;
        }
        Node newHead = slow.next;
        slow.next = null;
        fast.next = head;
        return newHead;
    }
}
