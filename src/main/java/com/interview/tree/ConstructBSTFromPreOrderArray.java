package com.interview.tree;

import java.util.ArrayDeque;
import java.util.Deque;

class Index{
    int index;
}
/**
 * http://www.geeksforgeeks.org/construct-bst-from-given-preorder-traversa/
 *
 * Builds a BST from its preorder traversal. Duplicates go to the right subtree.
 * Recursive version passes down the allowed (min, max) range; iterative version uses a stack of
 * ancestors still waiting for a right child. Both run in O(n) time and O(n) space.
 *
 * Test case
 * empty array
 * 1,2 or more elements in the array
 */
public class ConstructBSTFromPreOrderArray {

    public Node toBST(int[] preorder){
        Index index = new Index();
        return toBST(preorder, Long.MIN_VALUE, Long.MAX_VALUE, index);
    }
    
    //stack based version
    public Node toBSTIterative(int[] preorder){
        if(preorder == null || preorder.length == 0){
            return null;
        }
        Node root = Node.newNode(preorder[0]);
        Deque<Node> stack = new ArrayDeque<>();
        stack.push(root);
        for(int i = 1; i < preorder.length; i++){
            Node node = Node.newNode(preorder[i]);
            Node parent = null;
            //pop every ancestor smaller than or equal to the value; the last one popped is the parent
            while(!stack.isEmpty() && stack.peek().data <= preorder[i]){
                parent = stack.pop();
            }
            if(parent != null){
                parent.right = node;
            }else{
                stack.peek().left = node;
            }
            stack.push(node);
        }
        return root;
    }
    
    private Node toBST(int[] preorder, long min, long max, Index index){
        if(index.index >= preorder.length){
            return null;
        }
        if(preorder[index.index] < min || preorder[index.index] >= max){
            return null;
        }
        
        Node node = Node.newNode(preorder[index.index]);
        index.index++;
        node.left = toBST(preorder, min, node.data, index);
        node.right = toBST(preorder, node.data, max, index);
        return node;
    }
    
    public static void main(String[] args){
        int[] preorder = {10,5,1,7,40,50};
        ConstructBSTFromPreOrderArray poa = new ConstructBSTFromPreOrderArray();
        TreeTraversals tt = new TreeTraversals();
        Node root = poa.toBST(preorder);
        tt.preOrder(root);
        System.out.println();
        tt.inOrder(root);
        System.out.println();
        root = poa.toBSTIterative(preorder);
        tt.preOrder(root);
        System.out.println();
        tt.inOrder(root);
        System.out.println();
    }
}
