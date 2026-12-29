package com.interview.linklist;

/**
 * Reverses the list in groups of k nodes (the last group may be smaller), e.g. k = 3:
 * 1 2 3 4 5 6 7 8 becomes 3 2 1 6 5 4 8 7.
 * Time complexity O(n), space complexity O(n/k) for the recursion.
 *
 * http://www.geeksforgeeks.org/reverse-a-list-in-groups-of-given-size/
 * Test case
 * k less than or equal to 1
 * odd or even number of k
 * odd or even number of nodes in the list
 */
public class ReverseKNodes {

    public Node reverse(Node head, int k) {
        if (head == null || k <= 1) {
            return head;
        }
        Node front = null;
        Node middle = head;
        for (int i = 0; middle != null && i < k; i++) {
            Node end = middle.next;
            middle.next = front;
            front = middle;
            middle = end;
        }
        head.next = reverse(middle, k);
        return front;
    }

    public static void main(String[] args) {
        LinkList ll = new LinkList();
        Node head = null;
        for (int i = 1; i <= 8; i++) {
            head = ll.addNode(i, head);
        }
        ReverseKNodes rn = new ReverseKNodes();
        head = rn.reverse(head, 3);
        ll.printList(head);
    }
}
