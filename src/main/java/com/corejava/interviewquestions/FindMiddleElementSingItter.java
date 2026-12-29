package com.corejava.interviewquestions;

import com.corejava.ds.LinkedList;
import com.corejava.ds.Node;

import java.util.ArrayList;
import java.util.List;

/**
 * Middle of a singly linked list (the first middle for even lengths), once by copying to a list and once
 * in a single pass with slow/fast pointers. Both O(n) time; the pointer version uses O(1) space.
 */
public class FindMiddleElementSingItter {
    public static void main(String[] args) {
        Node root = new Node(1);
        for (int v = 2; v <= 4; v++) {
            LinkedList.addVal(root, v);
        }
        middleElementOld(root); // 2
        middleElementNew(root); // 2
        System.out.println();
        LinkedList.addVal(root, 5);
        middleElementOld(root); // 3
        middleElementNew(root); // 3
    }

    public static void middleElementNew(Node head) {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node slow = head;
        Node fast = head;
        while (fast.right != null && fast.right.right != null) {
            fast = fast.right.right;
            slow = slow.right;
        }
        System.out.println("Middle element is " + slow.val);
    }

    public static void middleElementOld(Node next) {
        List<Integer> al = new ArrayList<>();
        while (next != null) {
            al.add(next.val);
            next = next.right;
        }
        if (al.isEmpty()) {
            System.out.println("List is empty");
            return;
        }
        System.out.println("Middle element is " + al.get((al.size() - 1) / 2));
    }
}
