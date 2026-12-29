package com.interview.linklist;

/**
 * Adds two numbers whose digits are stored most-significant-digit first in linked lists, without
 * reversing the lists. The longer list is aligned with the shorter one, the common part is added
 * recursively (carry propagates back up the recursion) and then the carry is pushed through the
 * remaining prefix of the longer list.
 *
 * Time complexity O(m + n), space complexity O(m + n) for the result and the recursion stack.
 *
 * http://www.geeksforgeeks.org/sum-of-two-linked-lists/
 * Test cases:
 * Either list is null
 * Size of list1 is greater, equal or smaller than list2
 * Carry in the common part, carry in the remaining part, carry out of the most significant digit
 */
public class AddNumberRepresentedByLinkList {

    private int carry;

    /** Adds two equal length lists. */
    private Node addWithCarry(Node head1, Node head2) {
        if (head1 == null) {
            return null;
        }
        Node result = Node.newNode(0);
        result.next = addWithCarry(head1.next, head2.next);
        int r = head1.data + head2.data + carry;
        result.data = r % 10;
        carry = r / 10;
        return result;
    }

    /** Copies the nodes in [start, stop) adding the pending carry. */
    private Node addRemaining(Node start, Node stop) {
        if (start == stop) {
            return null;
        }
        Node result = Node.newNode(0);
        result.next = addRemaining(start.next, stop);
        int r = start.data + carry;
        result.data = r % 10;
        carry = r / 10;
        return result;
    }

    public Node add(Node head1, Node head2) {
        if (head1 == null) {
            return head2;
        }
        if (head2 == null) {
            return head1;
        }
        carry = 0;
        LinkList ll = new LinkList();
        int size1 = ll.size(head1);
        int size2 = ll.size(head2);
        Node larger = size1 >= size2 ? head1 : head2;
        Node smaller = size1 >= size2 ? head2 : head1;
        Node largerStart = larger;
        for (int diff = Math.abs(size1 - size2); diff > 0; diff--) {
            largerStart = largerStart.next;
        }
        Node result = addWithCarry(largerStart, smaller);
        Node prefix = addRemaining(larger, largerStart);
        if (carry != 0) {
            prefix = ll.addAtFront(Node.newNode(carry), prefix);
            carry = 0;
        }
        if (prefix == null) {
            return result;
        }
        Node tail = prefix;
        while (tail.next != null) {
            tail = tail.next;
        }
        tail.next = result;
        return prefix;
    }

    public static void main(String[] args) {
        LinkList ll = new LinkList();
        Node head = null;
        head = ll.addNode(9, head);
        head = ll.addNode(4, head);

        Node head1 = null;
        head1 = ll.addNode(9, head1);
        head1 = ll.addNode(1, head1);
        head1 = ll.addNode(2, head1);

        AddNumberRepresentedByLinkList anr = new AddNumberRepresentedByLinkList();
        // 94 + 912 = 1006
        ll.printList(anr.add(head, head1));
    }
}
