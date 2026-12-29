package com.interview.tree;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

/**
 * http://www.glassdoor.com/Interview/Create-an-iterator-to-traverse-a-binary-tree-When-the-next-function-is-called-on-the-binary-tree-return-the-value-at-the-QTN_674695.htm
 *
 * Inorder iterator using an explicit stack. next() is amortized O(1), space O(h).
 * Test cases: null tree.
 */
public class NextInorderSuccessorIterator {

    private Node root;
    private final Deque<Node> stack = new ArrayDeque<>();

    NextInorderSuccessorIterator(Node root){
        this.root = root;
    }
    
    public int next(){
        if(!hasNext()){
            throw new NoSuchElementException();
        }
        while(root != null){
            stack.push(root);
            root = root.left;
        }
        Node node = stack.pop();
        root = node.right;
        return node.data;
    }
    
    public boolean hasNext(){
        return root != null || !stack.isEmpty();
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
        NextInorderSuccessorIterator nis = new NextInorderSuccessorIterator(node);
        while(nis.hasNext()){
            System.out.println(nis.next());
        }
    }
}
