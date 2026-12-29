package com.corejava.ds;

import java.util.ArrayDeque;
import java.util.Deque;

/** Iterative post-order traversal with two stacks. O(n) time and space. */
public class PostOrderTree {

    public static void main(String[] args) {
        Node rootNode = new Node(25);
        rootNode.left = new Node(35);
        rootNode.right = new Node(45);
        rootNode.left.left = new Node(55);
        rootNode.left.right = new Node(65);
        rootNode.right.left = new Node(75);
        rootNode.right.right = new Node(85);
        iterativePostOrder(rootNode); // 55 65 35 75 85 45 25
    }

    private static void iterativePostOrder(Node rootNode) {
        if (rootNode == null) {
            return;
        }
        Deque<Node> nStack = new ArrayDeque<>();
        Deque<Integer> out = new ArrayDeque<>();
        nStack.push(rootNode);
        while (!nStack.isEmpty()) {
            Node currentNode = nStack.pop();
            out.push(currentNode.val);
            if (currentNode.left != null) {
                nStack.push(currentNode.left);
            }
            if (currentNode.right != null) {
                nStack.push(currentNode.right);
            }
        }
        while (!out.isEmpty()) {
            System.out.println(out.pop());
        }
    }
}
