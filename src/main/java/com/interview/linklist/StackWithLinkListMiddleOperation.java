package com.interview.linklist;

/**
 * Stack supporting push, pop, top, middle and deleteMiddle in O(1), backed by a doubly linked list
 * ({@code before} points towards the top) plus a pointer to the middle node.
 * The middle is the ceil(size/2)-th node counted from the top.
 *
 * http://www.geeksforgeeks.org/design-a-stack-with-find-middle-operation/
 * Test cases:
 * Delete middle with 1,2,3 element
 * Pop with 1,2,3 elements
 * Delete or pop when empty stack
 */
public class StackWithLinkListMiddleOperation {

    private Node head;
    private Node middle;
    private int size;

    public void push(int data) {
        Node node = Node.newNode(data);
        size++;
        if (head == null) {
            head = node;
            middle = node;
            return;
        }
        node.next = head;
        head.before = node;
        head = node;
        if (size % 2 == 0) {
            middle = middle.before;
        }
    }

    public boolean hasMore() {
        return size > 0;
    }

    public int size() {
        return size;
    }

    public int pop() {
        checkNotEmpty();
        size--;
        if (size % 2 != 0 || size == 0) {
            middle = middle.next;
        }
        int data = head.data;
        head = head.next;
        if (head != null) {
            head.before = null;
        }
        return data;
    }

    public int top() {
        checkNotEmpty();
        return head.data;
    }

    public int middle() {
        checkNotEmpty();
        return middle.data;
    }

    public int deleteMiddle() {
        checkNotEmpty();
        size--;
        int data = middle.data;
        if (middle == head) {
            middle = middle.next;
            head = head.next;
            if (head != null) {
                head.before = null;
            }
            return data;
        }

        Node before = middle.before;
        Node next = middle.next;
        before.next = next;
        if (next != null) {
            next.before = before;
        }
        middle = size % 2 == 0 ? before : next;
        return data;
    }

    private void checkNotEmpty() {
        if (size == 0) {
            throw new IllegalStateException("Stack is empty");
        }
    }

    public static void main(String[] args) {
        StackWithLinkListMiddleOperation swl = new StackWithLinkListMiddleOperation();
        for (int i = 1; i <= 6; i++) {
            swl.push(i);
            System.out.println(swl.top() + " " + swl.middle());
        }
        System.out.println();
        swl.pop();
        System.out.println(swl.top() + " " + swl.middle());
        swl.deleteMiddle();
        System.out.println(swl.top() + " " + swl.middle());
        swl.pop();
        System.out.println(swl.top() + " " + swl.middle());
        swl.deleteMiddle();
        System.out.println(swl.top() + " " + swl.middle());
        swl.pop();
        System.out.println(swl.top() + " " + swl.middle());
        swl.deleteMiddle();
        System.out.println("empty: " + !swl.hasMore());
    }
}
