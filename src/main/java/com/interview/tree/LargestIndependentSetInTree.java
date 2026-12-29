package com.interview.tree;

/**
 * http://www.geeksforgeeks.org/largest-independent-set-problem/
 *
 * Weighted version: maximizes the sum of node values in a set with no parent-child pair.
 * Memoized recursion storing the answer for each subtree in Node.lis (-1 means not computed,
 * so nodes must be created with Node.newNode). Time O(n), space O(h).
 */
public class LargestIndependentSetInTree {

    public int largestSet(Node root){
        if(root == null){
            return 0;
        }
        
        if(root.lis != -1){
            return root.lis;
        }
        //excl: root not in the set, so children are free to be included
        int excl = largestSet(root.left) + largestSet(root.right);
        //incl: root in the set, so only grandchildren subtrees can contribute
        int incl = root.data;
        if(root.left != null){
            incl += largestSet(root.left.left) + largestSet(root.left.right);
        }
        if(root.right != null){
            incl += largestSet(root.right.left) + largestSet(root.right.right);
        }
        root.lis = Math.max(incl, excl);
        return root.lis;
    }
    
    public static void main(String[] args){
        int[] inorder = {4,13,1,7,6,3,19};
        int[] preorder = {13,4,6,7,1,3,19};
        ConstructTreeFromInOrderPreOrder ctf = new ConstructTreeFromInOrderPreOrder();
        Node root = ctf.createTree(inorder, preorder);
        LargestIndependentSetInTree lis = new LargestIndependentSetInTree();
        System.out.println(lis.largestSet(root));
    }
}
