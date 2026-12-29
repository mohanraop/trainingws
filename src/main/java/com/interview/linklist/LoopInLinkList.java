package com.interview.linklist;

/**
 * Date 04/17/2016
 * @author tusrao
 *
 * Given a linked list, determine if it has a cycle in it, using Floyd's slow/fast pointer technique.
 *
 * Time complexity O(n)
 * Space complexity O(1)
 *
 * https://leetcode.com/problems/linked-list-cycle/
 */
public class LoopInLinkList {

    public boolean hasCycle(Node head) {
        Node slow = head;
        Node fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (slow == fast) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        LinkList ll = new LinkList();
        Node head = null;
        for (int i = 1; i <= 8; i++) {
            head = ll.addNode(i, head);
        }
        Node node1 = ll.find(head, 8);
        Node node2 = ll.find(head, 4);
        node1.next = node2;
        LoopInLinkList lll = new LoopInLinkList();
        System.out.println(lll.hasCycle(head));

        node2.next = null;
        System.out.println(lll.hasCycle(head));

        node1 = ll.find(head, 3);
        node2.next = node1;
        System.out.println(lll.hasCycle(head));
    }
}
