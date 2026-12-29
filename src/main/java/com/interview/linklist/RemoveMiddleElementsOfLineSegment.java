package com.interview.linklist;

/**
 * Given a linked list of points forming horizontal and vertical line segments, removes the points in the
 * middle of each segment so only the end points remain. Each node carries a {@link Point} in {@code obj}.
 *
 * Time complexity O(n), space complexity O(1).
 *
 * http://www.geeksforgeeks.org/given-linked-list-line-segments-remove-middle-points/
 * @author tusrao
 * Test cases:
 * 0 or more nodes
 * All points are edge of line segments so nothing gets removed
 * One long line so all points in between get removed
 */
public class RemoveMiddleElementsOfLineSegment {

    record Point(int x, int y) {
    }

    public void remove(Node head) {
        if (head == null) {
            return;
        }
        Node curr = head;
        while (curr.next != null && curr.next.next != null) {
            Point first = (Point) curr.obj;
            Point middle = (Point) curr.next.obj;
            Point last = (Point) curr.next.next.obj;
            boolean sameVertical = first.x() == middle.x() && middle.x() == last.x();
            boolean sameHorizontal = first.y() == middle.y() && middle.y() == last.y();
            if (sameVertical || sameHorizontal) {
                curr.next = curr.next.next;
            } else {
                curr = curr.next;
            }
        }
    }

    public static void main(String[] args) {
        LinkList ll = new LinkList();
        Node head = null;
        head = ll.addNode(1, head, new Point(0, 10));
        head = ll.addNode(2, head, new Point(1, 10));
        head = ll.addNode(3, head, new Point(5, 10));
        head = ll.addNode(4, head, new Point(7, 10));
        head = ll.addNode(5, head, new Point(7, 5));
        head = ll.addNode(6, head, new Point(20, 5));
        head = ll.addNode(7, head, new Point(40, 5));
        head = ll.addNode(8, head, new Point(40, 8));

        RemoveMiddleElementsOfLineSegment rme = new RemoveMiddleElementsOfLineSegment();
        rme.remove(head);
        ll.printList(head);
    }
}
