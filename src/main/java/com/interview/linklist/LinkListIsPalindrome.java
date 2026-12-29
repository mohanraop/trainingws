package com.interview.linklist;

/**
 * Checks whether a singly linked list is a palindrome using recursion: the recursion walks {@code end} to the
 * tail while a shared cursor ({@link NodeRef}) walks forward from the head as the recursion unwinds.
 *
 * Time complexity O(n), space complexity O(n) for the recursion stack.
 *
 * http://www.geeksforgeeks.org/function-to-check-if-a-singly-linked-list-is-palindrome/
 * Test cases:
 * odd number of nodes
 * even number of nodes
 * 0 1 or more nodes
 * palindrome list
 * non palindrome list
 */
public class LinkListIsPalindrome {

    public boolean isPalindrome(Node head) {
        NodeRef nodeRef = new NodeRef();
        nodeRef.node = head;
        return isPalindrome(nodeRef, head);
    }

    public boolean isPalindrome(NodeRef head, Node end) {
        if (end == null) {
            return true;
        }
        boolean r = isPalindrome(head, end.next) && head.node.data == end.data;
        head.next();
        return r;
    }

    public static void main(String[] args) {
        LinkList ll = new LinkList();
        Node head = null;
        for (int value : new int[]{1, 2, 3, 4, 3, 2, 1}) {
            head = ll.addNode(value, head);
        }
        LinkListIsPalindrome llp = new LinkListIsPalindrome();
        System.out.println(llp.isPalindrome(head));
    }
}
