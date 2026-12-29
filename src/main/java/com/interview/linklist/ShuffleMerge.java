package com.interview.linklist;

/**
 * http://www.geeksforgeeks.org/merge-a-linked-list-into-another-linked-list-at-alternate-positions/
 * Given two linklist shuffle merge them.
 * e.g head1 = {1->3->5}
 * head2 = {2->4}
 * result = {1->2->3->4->5}
 * Time complexity O(m + n). Space complexity O(1) iterative, O(min(m, n)) recursive.
 * Test cases
 * head1 is null and head2 is not
 * head2 is null and head1 is not
 * both are null
 * more nodes in head1 than head2
 * more nodes in head2 than head1
 * @author tusrao
 */
public class ShuffleMerge {

    public Node shuffleMergeRecursive(Node head1, Node head2) {
        if (head1 == null) {
            return head2;
        }
        if (head2 == null) {
            return head1;
        }
        Node rest = shuffleMergeRecursive(head1.next, head2.next);
        head1.next = head2;
        head2.next = rest;
        return head1;
    }

    /**
     * Size of list 1 is smaller, equal and larger than list 2
     */
    public Node shuffleMerge(Node head1, Node head2) {
        if (head1 == null) {
            return head2;
        }
        if (head2 == null) {
            return head1;
        }
        Node result = head1;
        Node prev = null;
        while (head1 != null && head2 != null) {
            Node next1 = head1.next;
            Node next2 = head2.next;
            head1.next = head2;
            head2.next = next1;
            prev = head2;
            head1 = next1;
            head2 = next2;
        }
        if (head2 != null) {
            prev.next = head2;
        }
        return result;
    }

    public static void main(String[] args) {
        LinkList ll = new LinkList();
        Node head1 = null;
        Node head2 = null;
        for (int value : new int[]{1, 3, 5, 7, 9}) {
            head1 = ll.addNode(value, head1);
        }
        for (int value : new int[]{2, 4, 6, 8, 10, 12, 14}) {
            head2 = ll.addNode(value, head2);
        }
        ShuffleMerge sm = new ShuffleMerge();
        Node result = sm.shuffleMerge(head1, head2);
        ll.printList(result);
    }
}
