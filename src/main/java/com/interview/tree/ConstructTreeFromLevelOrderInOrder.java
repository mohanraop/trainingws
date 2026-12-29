package com.interview.tree;

import java.util.HashMap;
import java.util.Map;

/**
 * http://www.geeksforgeeks.org/construct-tree-inorder-level-order-traversals/
 *
 * The first element of the level order is the root. Its position in the inorder splits the
 * remaining level order elements into the left and right subtrees' level orders (keeping their
 * relative order). Inorder positions come from a map, giving O(n^2) time and O(n^2) space in the
 * worst case. Works for any binary tree with unique values (inorder does not have to be sorted).
 *
 * Test cases
 * same length of inorder and level order array
 * all elements should be same in them
 * what to do if repetition happens. This logic only works for non repeated values
 * if inorder and levelorder were represented by string how would you handle multi digits
 * e.g 1234 we don't know if it is 12 34 or 1 2 3 4 or what. Maybe use brackets
 * (12)(3)(4) to differentiate between them.
 */
public class ConstructTreeFromLevelOrderInOrder {

    public Node constructTree(int[] inOrder, int[] levelOrder){
        Map<Integer, Integer> inorderIndex = new HashMap<>();
        for(int i = 0; i < inOrder.length; i++){
            inorderIndex.put(inOrder[i], i);
        }
        return constructTree(levelOrder, inorderIndex, 0, inOrder.length-1);
    }
    
    /**
     * Returns the level order elements (excluding the current root at index 0) whose inorder
     * position lies in [low, high], preserving their order.
     */
    private int[] extractArray(int[] levelOrder, Map<Integer, Integer> inorderIndex, int low, int high){
        int[] result = new int[Math.max(0, high - low + 1)];
        int p = 0;
        for(int i = 1; i < levelOrder.length && p < result.length; i++){
            int index = inorderIndex.get(levelOrder[i]);
            if(index >= low && index <= high){
                result[p++] = levelOrder[i];
            }
        }
        return result;
    }
    
    private Node constructTree(int[] levelOrder, Map<Integer, Integer> inorderIndex, int low, int high){
        if(low > high){
            return null;
        }
        int rootValue = levelOrder[0];
        Node n = Node.newNode(rootValue);
        int index = inorderIndex.get(rootValue);
        int[] left = extractArray(levelOrder, inorderIndex, low, index-1);
        int[] right = extractArray(levelOrder, inorderIndex, index+1, high);
        n.left = constructTree(left, inorderIndex, low, index-1);
        n.right = constructTree(right, inorderIndex, index+1, high);
        return n;
    }
    
    public static void main(String[] args){
        int[] inOrder = {4,8,10,12,14,20,22};
        int[] levelOrder = {20,8,22,4,12,10,14};
        ConstructTreeFromLevelOrderInOrder ctf = new ConstructTreeFromLevelOrderInOrder();
        Node root = ctf.constructTree(inOrder, levelOrder);
        LevelOrderTraversal lot = new LevelOrderTraversal();
        TreeTraversals tt = new TreeTraversals();
        tt.inOrder(root);
        System.out.println();
        lot.levelOrder(root);
        System.out.println();

        //not a BST: inorder is not sorted
        root = ctf.constructTree(new int[]{3,2,1}, new int[]{1,2,3});
        tt.inOrder(root);
        System.out.println();
        lot.levelOrder(root);
        System.out.println();
    }
    
}
