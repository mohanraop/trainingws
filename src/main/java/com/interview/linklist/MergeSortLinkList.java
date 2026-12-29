package com.interview.linklist;

/**
 * Merge sort on a singly linked list: split in the middle with slow/fast pointers, sort both halves
 * recursively and merge them. The merge is iterative so it does not use O(n) stack.
 * Stable. Time complexity O(n log n), space complexity O(log n) for the recursion.
 *
 * http://www.geeksforgeeks.org/merge-sort-for-linked-list/
 * Test cases
 * 0 nodes
 * 1 nodes
 * 2 nodes
 * 3 nodes
 * fully sorted
 * reverse sorted
 */
public class MergeSortLinkList {

    public Node sort(Node head, boolean isAscending) {
        if (head == null || head.next == null) {
            return head;
        }
        Node head1 = frontBackSplit(head);
        head = sort(head, isAscending);
        head1 = sort(head1, isAscending);
        return sortedMerge(head, head1, isAscending);
    }

    private Node sortedMerge(Node head1, Node head2, boolean isAscending) {
        Node dummy = new Node();
        Node tail = dummy;
        while (head1 != null && head2 != null) {
            boolean takeFirst = isAscending ? head1.data <= head2.data : head1.data >= head2.data;
            if (takeFirst) {
                tail.next = head1;
                head1 = head1.next;
            } else {
                tail.next = head2;
                head2 = head2.next;
            }
            tail = tail.next;
        }
        tail.next = head1 != null ? head1 : head2;
        return dummy.next;
    }

    /** Cuts the list after its middle node and returns the head of the second half. */
    private Node frontBackSplit(Node head) {
        Node slow = head;
        Node fast = head.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        Node newHead = slow.next;
        slow.next = null;
        return newHead;
    }

    public static void main(String[] args) {
        MergeSortLinkList msll = new MergeSortLinkList();
        LinkList ll = new LinkList();
        Node head = null;
        for (int value : new int[]{11, 12, -3, 45, 5}) {
            head = ll.addNode(value, head);
        }
        head = msll.sort(head, false);
        ll.printList(head);
    }
}
