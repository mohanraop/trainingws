package com.interview.tree;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

/**
 * Next inorder iterator of two trees.
 * Merging tree to print one result: runs two inorder stack iterators side by side and always
 * returns the smaller head. next() is amortized O(1), space O(h1 + h2).
 */
public class NextInorderSuccessorOfTwoTree {

    private Node root1;
    private Node root2;
    private final Deque<Node> stack1 = new ArrayDeque<>();
    private final Deque<Node> stack2 = new ArrayDeque<>();

    NextInorderSuccessorOfTwoTree(Node root1, Node root2) {
        this.root1 = root1;
        this.root2 = root2;
    }

    public boolean hasNext() {
        return root1 != null || !stack1.isEmpty() || root2 != null || !stack2.isEmpty();
    }

    public Node next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        while (root1 != null) {
            stack1.push(root1);
            root1 = root1.left;
        }
        while (root2 != null) {
            stack2.push(root2);
            root2 = root2.left;
        }
        Node node;
        if (stack2.isEmpty() || (!stack1.isEmpty() && stack1.peek().data <= stack2.peek().data)) {
            node = stack1.pop();
            root1 = node.right;
        } else {
            node = stack2.pop();
            root2 = node.right;
        }
        return node;
    }
    
    public static void main(String[] args){
        BinaryTree bt = new BinaryTree();
        Node node = null;
        node = bt.addNode(10, node);
        node = bt.addNode(-5, node);
        node = bt.addNode(7, node);
        node = bt.addNode(20, node);
        node = bt.addNode(3, node);
        node = bt.addNode(14, node);
     
        Node node1 = null;
        node1 = bt.addNode(8, node1);
        node1 = bt.addNode(-10, node1);
        node1 = bt.addNode(18, node1);
        node1 = bt.addNode(2, node1);
        node1 = bt.addNode(11, node1);
        
        NextInorderSuccessorOfTwoTree nis = new NextInorderSuccessorOfTwoTree(node, node1);
        while(nis.hasNext()){
            System.out.println(nis.next().data);
        }
    }
}
