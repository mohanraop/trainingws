package com.interview.tree;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * http://www.geeksforgeeks.org/merge-two-bsts-with-limited-extra-space/
 * Test cases
 * Both tree are null
 * One of the tree is null
 * All elements of one tree occur before other tree
 * All elements of one tree occur after other tree
 * Elements are mixed
 * All same elements
 *
 * Two simultaneous iterative inorder traversals merged like a merge step.
 * Time O(m + n), space O(h1 + h2).
 */
public class PrintTwoBSTInSortedForm {

    public void print(Node root1, Node root2){
        Deque<Node> s1 = new ArrayDeque<>();
        Deque<Node> s2 = new ArrayDeque<>();
        
        while(root1 != null || root2 != null || !s1.isEmpty() || !s2.isEmpty()){
            //push the left spine of both trees so each stack top holds that tree's next smallest
            while(root1 != null){
                s1.push(root1);
                root1 = root1.left;
            }
            while(root2 != null){
                s2.push(root2);
                root2 = root2.left;
            }
            if(s2.isEmpty() || (!s1.isEmpty() && s1.peek().data <= s2.peek().data)){
                Node node = s1.pop();
                System.out.println(node.data);
                root1 = node.right;
            }else{
                Node node = s2.pop();
                System.out.println(node.data);
                root2 = node.right;
            }
        }
    }
    
    public static void main(String[] args){
        PrintTwoBSTInSortedForm ptb = new PrintTwoBSTInSortedForm();
        BinaryTree bt = new BinaryTree();
        Node head = null;
        head = bt.addNode(10, head);
        head = bt.addNode(15, head);
        head = bt.addNode(5, head);
        head = bt.addNode(7, head);
        head = bt.addNode(19, head);
        head = bt.addNode(20, head);
        head = bt.addNode(-1, head);
    
        Node head1 = null;
        head1 = bt.addNode(-4, head1);
        head1 = bt.addNode(-3, head1);
        head1 = bt.addNode(6, head1);
        head1 = bt.addNode(11, head1);
        head1 = bt.addNode(22, head1);
        head1 = bt.addNode(26, head1);
        
        ptb.print(head, head1);
    }
}
