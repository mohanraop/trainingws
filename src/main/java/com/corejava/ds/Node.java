package com.corejava.ds;

/** Binary tree node; also used as a singly linked list node via {@code right}. */
public class Node {
    public Integer val;
    public Node left, right;

    public Node(Integer val) {
        this.val = val;
    }
}
