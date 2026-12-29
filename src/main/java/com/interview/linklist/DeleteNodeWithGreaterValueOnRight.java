package com.interview.linklist;

/**
 * Deletes every node which has a strictly greater value somewhere to its right.
 *
 * Technique: reverse the list, walk it once keeping the running maximum and dropping every node smaller
 * than that maximum, then reverse it back.
 * Time complexity O(n), space complexity O(1) (no recursion, so long lists cannot overflow the stack).
 *
 * http://www.geeksforgeeks.org/delete-nodes-which-have-a-greater-value-on-right-side/
 * Test cases
 * Sorted list
 * reverse sorted list
 * 0 1 or more nodes in the list
 */
public class DeleteNodeWithGreaterValueOnRight {

    public Node deleteNodes(Node head) {
        if (head == null) {
            return null;
        }
        LinkList ll = new LinkList();
        Node reversed = ll.reverse(head);
        Node current = reversed;
        int maxFound = current.data;
        while (current.next != null) {
            if (current.next.data < maxFound) {
                current.next = current.next.next;
            } else {
                current = current.next;
                maxFound = current.data;
            }
        }
        return ll.reverse(reversed);
    }

    public static void main(String[] args) {
        DeleteNodeWithGreaterValueOnRight dng = new DeleteNodeWithGreaterValueOnRight();
        LinkList ll = new LinkList();
        Node head = null;
        for (int value : new int[]{12, 15, 10, 11, 5, 6, 2, 3}) {
            head = ll.addNode(value, head);
        }
        head = dng.deleteNodes(head);
        ll.printList(head); // 15 11 6 3
    }
}
