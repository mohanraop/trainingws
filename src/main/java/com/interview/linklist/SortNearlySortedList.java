package com.interview.linklist;

/**
 * Given a linklist which has individual sorted components sort the entire list
 * e.g 1-3-6-8-4-5-10-7-9
 * Here 1,3,6,8 are sorted, 4,5,10 are sorted and 7,9 are sorted
 *
 * Every ascending run is cut off and merged into the result built so far.
 * Time complexity O(n * r) for r runs, space complexity O(1) (iterative merge).
 *
 * Test case
 * null node
 * 1 node
 * 2 sorted nodes
 * 2 reverse sorted nodes
 * 3 reverse sorted nodes
 * 4 nodes 2 each sorted among themselves
 * runs containing equal values
 */
public class SortNearlySortedList {

    public Node sort(Node head) {
        Node result = null;
        Node start = head;
        while (head != null && head.next != null) {
            if (head.data <= head.next.data) {
                head = head.next;
            } else {
                Node temp = head.next;
                head.next = null;
                result = merge(result, start);
                head = temp;
                start = temp;
            }
        }
        return merge(result, start);
    }

    private Node merge(Node head1, Node head2) {
        Node dummy = new Node();
        Node tail = dummy;
        while (head1 != null && head2 != null) {
            if (head1.data <= head2.data) {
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

    public static void main(String[] args) {
        LinkList ll = new LinkList();
        Node head = null;
        for (int value : new int[]{1, 2, 3, 7, 5, 6, 13, 11, 12}) {
            head = ll.addNode(value, head);
        }
        SortNearlySortedList sns = new SortNearlySortedList();
        head = sns.sort(head);
        ll.printList(head);
    }
}
