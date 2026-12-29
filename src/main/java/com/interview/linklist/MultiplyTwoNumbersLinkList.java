package com.interview.linklist;

/**
 * Multiply two non-negative numbers whose digits are stored most-significant-digit first in linked lists.
 *
 * Idea (school multiplication): reverse both inputs, multiply every digit of head2 with all digits of head1.
 * Each partial product is built as a doubly linked list (currentResult) and added, shifted by one more
 * position each time, into the running result. The input lists are restored before returning.
 *
 * Time complexity O(m * n), space complexity O(m + n) for the result.
 */
public class MultiplyTwoNumbersLinkList {

    public Node multiply(Node head1, Node head2) {
        if (head1 == null || head2 == null) {
            return null;
        }
        LinkList ll = new LinkList();
        Node reversed1 = ll.reverse(head1);
        Node reversed2 = ll.reverse(head2);
        DoubleLinkList dll = new DoubleLinkList();
        Node result = null;
        // node of result which lines up with the least significant digit of the next partial product
        Node resultStart = null;

        for (Node digit2 = reversed2; digit2 != null; digit2 = digit2.next) {
            Node currentResult = null;
            Node currentTail = null;
            int carry = 0;
            for (Node digit1 = reversed1; digit1 != null; digit1 = digit1.next) {
                int r = digit1.data * digit2.data + carry;
                carry = r / 10;
                currentResult = dll.addAtFront(currentResult, r % 10);
                if (currentTail == null) {
                    currentTail = currentResult;
                }
            }
            if (carry != 0) {
                dll.addAtFront(currentResult, carry);
            }
            if (result == null) {
                result = add(null, currentTail);
                resultStart = result;
            } else {
                result = add(resultStart, currentTail);
                resultStart = resultStart.before;
            }
        }
        while (result.before != null) {
            result = result.before;
        }
        ll.reverse(reversed1);
        ll.reverse(reversed2);
        return stripLeadingZeros(result);
    }

    /**
     * Adds the number ending at {@code currentResult} (walked via before) to the digits strictly before
     * {@code result}, and links the sum in front of {@code result}. Returns {@code result}.
     */
    private Node add(Node result, Node currentResult) {
        if (currentResult == null) {
            return result;
        }
        if (result == null) {
            return currentResult;
        }

        Node r1 = result.before;
        Node addResult = null;
        int carry = 0;
        while (r1 != null || currentResult != null) {
            int r = carry;
            if (r1 != null) {
                r += r1.data;
                r1 = r1.before;
            }
            if (currentResult != null) {
                r += currentResult.data;
                currentResult = currentResult.before;
            }
            addResult = prepend(addResult, r % 10);
            carry = r / 10;
        }
        if (carry != 0) {
            addResult = prepend(addResult, carry);
        }

        while (addResult.next != null) {
            addResult = addResult.next;
        }
        addResult.next = result;
        result.before = addResult;
        return result;
    }

    private Node prepend(Node head, int data) {
        Node newNode = Node.newNode(data);
        if (head != null) {
            head.before = newNode;
            newNode.next = head;
        }
        return newNode;
    }

    private Node stripLeadingZeros(Node head) {
        while (head.data == 0 && head.next != null) {
            head = head.next;
            head.before = null;
        }
        return head;
    }

    public static void main(String[] args) {
        MultiplyTwoNumbersLinkList mtn = new MultiplyTwoNumbersLinkList();
        LinkList ll = new LinkList();
        Node head1 = null;
        for (int digit : new int[]{2, 3, 5, 0, 1}) {
            head1 = ll.addNode(digit, head1);
        }
        Node head2 = null;
        for (int digit : new int[]{5, 7, 8}) {
            head2 = ll.addNode(digit, head2);
        }
        // 23501 * 578 = 13583578
        ll.printList(mtn.multiply(head1, head2));
    }
}
