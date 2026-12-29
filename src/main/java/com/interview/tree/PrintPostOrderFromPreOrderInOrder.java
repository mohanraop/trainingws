package com.interview.tree;

import java.util.HashMap;
import java.util.Map;

/**
 * Date 11/02/2015
 * @author mohan rao
 *
 * Given a preorder/inorder traversal of binary tree create postorder traversal of binary tree
 * without creating the tree.
 *
 * Postorder is filled from the back: root, then the right subtree, then the left subtree.
 * Inorder positions are looked up in a map. Values must be unique.
 *
 * Time complexity - O(n), space O(n)
 *
 * References
 * http://www.geeksforgeeks.org/print-postorder-from-given-inorder-and-preorder-traversals/
 */
public class PrintPostOrderFromPreOrderInOrder {

    public int[] postOrder(int[] preorder, int[] inorder) {
        int[] post = new int[inorder.length];
        Map<Integer, Integer> inorderIndex = new HashMap<>();
        for (int i = 0; i < inorder.length; i++) {
            inorderIndex.put(inorder[i], i);
        }
        int[] postIndex = {post.length - 1};
        postOrder(preorder, inorderIndex, post, 0, inorder.length - 1, 0, postIndex);
        return post;
    }

    private void postOrder(int[] preorder, Map<Integer, Integer> inorderIndex, int[] post, int low, int high,
                           int preIndex, int[] postIndex) {
        if (low > high) {
            return;
        }
        post[postIndex[0]--] = preorder[preIndex];
        int i = inorderIndex.get(preorder[preIndex]);
        postOrder(preorder, inorderIndex, post, i + 1, high, preIndex + (i - low) + 1, postIndex);
        postOrder(preorder, inorderIndex, post, low, i - 1, preIndex + 1, postIndex);
    }

    public static void main(String[] args) {
        int[] preorder = {10, 5, 3, 21, 20, 18, 9, 16};
        int[] inorder = {3, 5, 21, 10, 18, 9, 20, 16};
        PrintPostOrderFromPreOrderInOrder ppp = new PrintPostOrderFromPreOrderInOrder();
        int[] postorder = ppp.postOrder(preorder, inorder);
        for (int i : postorder) {
            System.out.print(i + " ");
        }
        System.out.println();
    }
}
