package com.corejava.ds;

/**
 * Adds two non-negative numbers stored as linked lists (via {@code right}) with the least significant digit first.
 * The result uses the same digit order. O(max(m, n)) time, O(max(m, n)) space for the result.
 */
public class AddTwoNumberLinkedList {
    public Node addList(Node l1Root, Node l2Root) {
        Node dummy = new Node(0);
        Node tail = dummy;
        int carry = 0;
        while (l1Root != null || l2Root != null || carry != 0) {
            int sum = carry;
            if (l1Root != null) {
                sum += l1Root.val;
                l1Root = l1Root.right;
            }
            if (l2Root != null) {
                sum += l2Root.val;
                l2Root = l2Root.right;
            }
            carry = sum / 10;
            tail.right = new Node(sum % 10);
            tail = tail.right;
        }
        return dummy.right;
    }

    private static Node digits(int... ds) {
        Node dummy = new Node(0);
        Node tail = dummy;
        for (int d : ds) {
            tail.right = new Node(d);
            tail = tail.right;
        }
        return dummy.right;
    }

    public static void main(String[] args) {
        // 342 + 465 = 807 -> stored as 2-4-3 and 5-6-4, result 7-0-8
        LinkedList.printList(new AddTwoNumberLinkedList().addList(digits(2, 4, 3), digits(5, 6, 4)));
        // 99 + 1 = 100 -> 9-9 and 1, result 0-0-1
        LinkedList.printList(new AddTwoNumberLinkedList().addList(digits(9, 9), digits(1)));
    }
}
