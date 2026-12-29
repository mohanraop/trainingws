package com.interview.linklist;

/**
 * Basic doubly linked list helpers ({@code before} is the previous pointer).
 */
public class DoubleLinkList {

    /**
     * Appends at the tail. O(n).
     */
    public Node addNode(Node head, int data) {
        Node newNode = Node.newNode(data);
        if (head == null) {
            return newNode;
        }
        Node current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = newNode;
        newNode.before = current;
        return head;
    }

    /**
     * Prepends and returns the new head. O(1).
     */
    public Node addAtFront(Node head, int data) {
        Node newNode = Node.newNode(data);
        if (head == null) {
            return newNode;
        }
        newNode.next = head;
        head.before = newNode;
        return newNode;
    }

    public void print(Node head) {
        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
        System.out.println();
    }

    /**
     * Prints the list forwards and then backwards, which verifies both sets of links.
     */
    public void printFrontBack(Node head) {
        Node prev = null;
        while (head != null) {
            System.out.print(head.data + " ");
            prev = head;
            head = head.next;
        }
        System.out.println();
        while (prev != null) {
            System.out.print(prev.data + " ");
            prev = prev.before;
        }
        System.out.println();
    }

    public Node find(Node head, int data) {
        while (head != null) {
            if (head.data == data) {
                return head;
            }
            head = head.next;
        }
        return null;
    }

    public static void main(String[] args) {
        DoubleLinkList dll = new DoubleLinkList();
        Node head = null;
        for (int i = 1; i <= 5; i++) {
            head = dll.addNode(head, i);
        }
        dll.printFrontBack(head);
    }
}
