package com.interview.linklist;

/**
 * Quick sort on a singly linked list using the first node as pivot: nodes are partitioned into a
 * "smaller" and a "larger or equal" list, both are sorted recursively and then concatenated around the pivot.
 *
 * Time complexity O(n log n) on average, O(n^2) worst case (already sorted input or many equal values).
 * Space complexity O(log n) average / O(n) worst case for the recursion.
 *
 * http://www.geeksforgeeks.org/quicksort-on-singly-linked-list/
 * Test cases
 * 0 1 or more nodes
 * sorted reverse sorted nodes
 */
public class QuickSortSingleLinkList {

    /**
     * Head and tail of a sorted sub list. Returning the tail from each recursion avoids walking to the
     * tail of the left side in every call.
     */
    private record HeadTail(Node head, Node tail) {
    }

    /**
     * Simple version which walks to the tail of the left partition in every recursion.
     */
    public Node quickSort(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node smaller = null;
        Node larger = null;
        Node pivot = head;
        Node temp = head.next;
        pivot.next = null;
        LinkList ll = new LinkList();
        while (temp != null) {
            Node next = temp.next;
            if (temp.data < pivot.data) {
                smaller = ll.addAtFront(temp, smaller);
            } else {
                larger = ll.addAtFront(temp, larger);
            }
            temp = next;
        }

        smaller = quickSort(smaller);
        pivot.next = quickSort(larger);
        if (smaller == null) {
            return pivot;
        }
        // this walk is the costly part which quickSortFaster avoids by keeping the tail.
        Node tail = smaller;
        while (tail.next != null) {
            tail = tail.next;
        }
        tail.next = pivot;
        return smaller;
    }

    public Node quickSortFaster(Node head) {
        return quickSortUtil(head).head();
    }

    private HeadTail quickSortUtil(Node head) {
        if (head == null || head.next == null) {
            return new HeadTail(head, head);
        }
        LinkList ll = new LinkList();
        Node leftHead = null;
        Node rightHead = null;

        Node curr = head.next;
        head.next = null;
        while (curr != null) {
            Node next = curr.next;
            if (curr.data < head.data) {
                leftHead = ll.addAtFront(curr, leftHead);
            } else {
                rightHead = ll.addAtFront(curr, rightHead);
            }
            curr = next;
        }
        HeadTail leftSide = quickSortUtil(leftHead);
        HeadTail rightSide = quickSortUtil(rightHead);

        Node resultHead = head;
        Node resultTail = head;
        if (leftSide.tail() != null) {
            leftSide.tail().next = head;
            resultHead = leftSide.head();
        }
        if (rightSide.head() != null) {
            head.next = rightSide.head();
            resultTail = rightSide.tail();
        }
        return new HeadTail(resultHead, resultTail);
    }

    public static void main(String[] args) {
        QuickSortSingleLinkList qss = new QuickSortSingleLinkList();
        LinkList ll = new LinkList();
        Node head = null;
        for (int value : new int[]{11, 2, -1, 50, 13, -5, 10, 8}) {
            head = ll.addNode(value, head);
        }
        head = qss.quickSortFaster(head);
        ll.printList(head);
    }
}
