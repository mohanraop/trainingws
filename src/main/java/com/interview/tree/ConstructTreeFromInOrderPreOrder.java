package com.interview.tree;

import java.util.HashMap;
import java.util.Map;

/**
 * http://www.geeksforgeeks.org/construct-tree-from-given-inorder-and-preorder-traversal/
 *
 * The next preorder element is always the root of the current inorder range; its position in
 * inorder splits the range into left and right subtrees. Positions are looked up in a map, so
 * the whole construction is O(n) time and O(n) space. Values must be unique.
 *
 * Test cases:
 * Empty tree
 * One node tree
 * All left side tree
 * All right side tree
 * Mixed tree
 * Full tree
 * complete tree
 */
public class ConstructTreeFromInOrderPreOrder {

    public Node createTree(int[] inorder, int[] preorder){
        Map<Integer, Integer> inorderIndex = new HashMap<>();
        for(int i = 0; i < inorder.length; i++){
            inorderIndex.put(inorder[i], i);
        }
        int[] preIndex = {0};
        return createTree(preorder, inorderIndex, preIndex, 0, inorder.length-1);
    }
    
    private Node createTree(int[] preorder, Map<Integer, Integer> inorderIndex, int[] preIndex, int start, int end){
        if(start > end){
            return null;
        }
        int rootValue = preorder[preIndex[0]++];
        int i = inorderIndex.get(rootValue);
        Node node = Node.newNode(rootValue);
        node.left = createTree(preorder, inorderIndex, preIndex, start, i-1);
        node.right = createTree(preorder, inorderIndex, preIndex, i+1, end);
        return node;
    }
}
