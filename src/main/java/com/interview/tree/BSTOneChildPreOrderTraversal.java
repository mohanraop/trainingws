package com.interview.tree;

/**
 * http://www.geeksforgeeks.org/check-if-each-internal-node-of-a-bst-has-exactly-one-child/
 *
 * Given the preorder traversal of a BST, checks whether every internal node has exactly one child.
 * Each next element narrows the allowed (min, max) window. Time O(n), space O(1).
 */
public class BSTOneChildPreOrderTraversal {

    public boolean isBST(int[] input){
        if(input == null || input.length == 0){
            return true;
        }
        int max = Integer.MAX_VALUE;
        int min = Integer.MIN_VALUE;
        for(int i = 0; i < input.length-1; i++){
            if(input[i] <= min || input[i] >= max){
                return false;
            }
            if(input[i+1] < input[i]){
                max = input[i];
            }else{
                min = input[i];
            }
        }
        int last = input[input.length-1];
        return last < max && last > min;
    }
    
    public static void main(String[] args){
        int[] input = {20,10,14,15,17};
        BSTOneChildPreOrderTraversal boc = new BSTOneChildPreOrderTraversal();
        System.out.println(boc.isBST(input));
    }
}
