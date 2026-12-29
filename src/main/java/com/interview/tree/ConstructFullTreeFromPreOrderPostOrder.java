package com.interview.tree;

/**
 * http://www.geeksforgeeks.org/full-and-complete-binary-tree-from-given-preorder-and-postorder-traversals/
 * Full tree is a tree with all nodes with either 0 or 2 child. Never has 1 child.
 * Test cases
 * Empty tree
 * Tree with big on left side
 * Tree with big on right side
 *
 * Time O(n^2) in the worst case because of the linear search in postorder, space O(h).
 */
public class ConstructFullTreeFromPreOrderPostOrder {

    public Node constructTree(int[] preorder, int[] postorder){
        if(preorder == null || preorder.length == 0){
            return null;
        }
        return constructTree(preorder, postorder, 0, postorder.length-2, 0);
    }
    
    private Node constructTree(int preorder[],int postorder[],int low,int high,int index){

        Node node = Node.newNode(preorder[index]);
        if(low > high || index >= preorder.length-1){
            return node;
        }
        
        int i;
        //find the left child (next preorder element) in postorder; everything up to it is the left subtree
        for(i=low; i <= high; i++){
            if(preorder[index+1] == postorder[i]){
                break;
            }
        }
        node.left = constructTree(preorder, postorder, low, i-1, index+1);
        node.right = constructTree(preorder, postorder, i+1, high-1, index + i-low+2);
        return node;
    }
    
    public static void main(String[] args){
        ConstructFullTreeFromPreOrderPostOrder cft = new ConstructFullTreeFromPreOrderPostOrder();
        int[] preorder = {1,2,3,6,7,8,9};
        int[] postorder = {2,6,8,9,7,3,1};
        Node root = cft.constructTree(preorder, postorder);
        TreeTraversals tt = new TreeTraversals();
        tt.inOrder(root);
        System.out.println();
        tt.preOrder(root);
        System.out.println();
        tt.postOrder(root);
        System.out.println();
    }
}
