package com.interview.linklist;

/**
 * Mutable reference to a {@link Node}; lets recursive helpers advance a shared cursor.
 */
class NodeRef {
    Node node;

    public void next() {
        node = node.next;
    }
}

/**
 * Node shared by all the linked list examples in this package.
 * {@code before} is used as the previous pointer of a doubly linked list (or the left child when a list is
 * turned into a tree), {@code child} for multi-level lists and {@code obj} for an optional payload.
 */
class Node {
    int data;
    Node next;
    Node before;
    Node child;
    Object obj;

    public static Node newNode(int data, Object... obj) {
        Node n = new Node();
        n.data = data;
        if (obj.length > 0) {
            n.obj = obj[0];
        }
        return n;
    }
}

/**
 * Basic singly linked list helpers (append, prepend, iterative and recursive reverse, find, size)
 * used by the other examples in this package.
 */
public class LinkList {

    /**
     * Appends a node at the tail. O(n).
     */
    public Node addNode(int data, Node head, Object... obj) {
        Node n = obj.length > 0 ? Node.newNode(data, obj[0]) : Node.newNode(data);
        if (head == null) {
            return n;
        }
        Node tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }
        tail.next = n;
        return head;
    }

    /**
     * Puts {@code node} in front of {@code head} and returns the new head. O(1).
     */
    public Node addAtFront(Node node, Node head) {
        node.next = head;
        return node;
    }

    public Node addAtFront(int data, Node head) {
        return addAtFront(Node.newNode(data), head);
    }

    /**
     * Iterative reverse. O(n) time, O(1) space.
     */
    public Node reverse(Node head) {
        Node prev = null;
        Node current = head;
        while (current != null) {
            Node next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }
        return prev;
    }

    /**
     * Recursive reverse. O(n) time, O(n) stack.
     */
    public Node reverseRecursiveEasy(Node head) {
        if (head == null || head.next == null) {
            return head;
        }
        Node reversedList = reverseRecursiveEasy(head.next);
        head.next.next = head;
        head.next = null;
        return reversedList;
    }

    /**
     * Recursive reverse which returns the new head through {@code headRef}.
     */
    public void reverseRecursive(NodeRef headRef) {
        Node first = headRef.node;
        if (first == null || first.next == null) {
            return;
        }
        NodeRef restRef = new NodeRef();
        restRef.node = first.next;
        reverseRecursive(restRef);
        first.next.next = first;
        first.next = null;
        headRef.node = restRef.node;
    }

    public void printList(Node head) {
        while (head != null) {
            System.out.println(head.data);
            head = head.next;
        }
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

    public int size(Node head) {
        int size = 0;
        while (head != null) {
            size++;
            head = head.next;
        }
        return size;
    }

    public static void main(String[] args) {
        LinkList ll = new LinkList();
        Node head = null;
        for (int i = 1; i <= 6; i++) {
            head = ll.addNode(i, head);
        }
        ll.printList(head);

        System.out.println();
        head = ll.reverseRecursiveEasy(head);
        ll.printList(head);

        System.out.println();
        NodeRef headRef = new NodeRef();
        headRef.node = head;
        ll.reverseRecursive(headRef);
        ll.printList(headRef.node);
    }
}
