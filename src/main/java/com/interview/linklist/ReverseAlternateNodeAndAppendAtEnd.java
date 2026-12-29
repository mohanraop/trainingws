package com.interview.linklist;

/**
 * Removes every alternate node (2nd, 4th, ...), reverses those removed nodes and appends them at the end,
 * e.g. 1 2 3 4 5 6 becomes 1 3 5 6 4 2.
 * Time complexity O(n), space complexity O(1).
 *
 * http://www.geeksforgeeks.org/given-linked-list-reverse-alternate-nodes-append-end/
 * Test case
 * Empty list, even and odd number of nodes
 */
public class ReverseAlternateNodeAndAppendAtEnd {

    public void act(Node head) {
        if (head == null) {
            return;
        }
        Node removed = null;
        LinkList ll = new LinkList();
        while (head.next != null) {
            Node temp = head.next;
            head.next = temp.next;
            removed = ll.addAtFront(temp, removed);
            if (head.next == null) {
                break;
            }
            head = head.next;
        }
        head.next = removed;
    }

    public static void main(String[] args) {
        LinkList ll = new LinkList();
        Node head = null;
        for (int i = 1; i <= 6; i++) {
            head = ll.addNode(i, head);
        }
        ReverseAlternateNodeAndAppendAtEnd ran = new ReverseAlternateNodeAndAppendAtEnd();
        ran.act(head);
        ll.printList(head);
    }
}
