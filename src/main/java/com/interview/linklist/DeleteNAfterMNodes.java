package com.interview.linklist;

/**
 * Keeps m nodes, then deletes the next n nodes, and repeats until the end of the list.
 *
 * Time complexity O(size of list), space complexity O(1).
 *
 * http://www.geeksforgeeks.org/delete-n-nodes-after-m-nodes-of-a-linked-list/
 * Test cases:
 * neg value of m and/or n - not allowed
 * 0 value of m - not allowed, 0 value of n - nothing deleted
 * even n and m
 * odd n and m
 * odd size of the list
 * even size of the list
 */
public class DeleteNAfterMNodes {

    public void deleteNAfterMNodes(Node head, int m, int n) {
        if (m < 1 || n < 0) {
            throw new IllegalArgumentException("m must be >= 1 and n must be >= 0");
        }
        while (head != null) {
            for (int i = 0; head != null && i < m - 1; i++) {
                head = head.next;
            }
            if (head == null) {
                break;
            }
            Node temp = head.next;
            for (int i = 0; temp != null && i < n; i++) {
                temp = temp.next;
            }
            head.next = temp;
            head = temp;
        }
    }

    public static void main(String[] args) {
        DeleteNAfterMNodes daf = new DeleteNAfterMNodes();
        LinkList ll = new LinkList();
        Node head = null;
        for (int i = 1; i <= 6; i++) {
            head = ll.addNode(i, head);
        }
        daf.deleteNAfterMNodes(head, 3, 2);
        ll.printList(head);
    }
}
