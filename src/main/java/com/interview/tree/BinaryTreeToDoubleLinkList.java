package com.interview.tree;

/**
 * http://www.geeksforgeeks.org/convert-given-binary-tree-doubly-linked-list-set-3/
 *
 * In-place conversion of a binary tree to a doubly linked list in inorder sequence, using
 * left as prev and right as next. Time O(n), space O(h).
 */
public class BinaryTreeToDoubleLinkList {

    /**
     * @return head of the resulting list (leftmost node of the tree), or null for an empty tree
     */
    public Node toDoubleLL(Node root){
        NodeRef prev = new NodeRef();
        toDoubleLL(root,prev);
        Node head = prev.node;
        while(head != null && head.left != null){
            head = head.left;
        }
        return head;
    }
    
    private void toDoubleLL(Node root, NodeRef prev){
        if(root == null){
            return;
        }
        toDoubleLL(root.left,prev);
        if(prev.node != null){
            prev.node.right = root;
            root.left = prev.node;
        }
        prev.node = root;
        toDoubleLL(root.right,prev);
    }
    
    public void print(Node root){
        Node curr = null;
        System.out.print("Forward: ");
        while(root != null){
            curr = root;
            System.out.print(root.data + " ");
            root = root.right;
        }
        System.out.println();
        System.out.print("Backward: ");
        root = curr;
        while(root != null){
            System.out.print(root.data + " ");
            root = root.left;
        }
    }
    
    public static void main(String[] args){
        BinaryTreeToDoubleLinkList btd = new BinaryTreeToDoubleLinkList();  
        BinaryTree bt = new BinaryTree();
        Node head = null;
        head = bt.addNode(100, head);
        head = bt.addNode(90, head);
        head = bt.addNode(10, head);
        head = bt.addNode(15, head);
        head = bt.addNode(25, head);
        head = bt.addNode(5, head);
        head = bt.addNode(7, head);
        head = bt.addNode(-7, head);
        head = btd.toDoubleLL(head);
        btd.print(head);
    }
}
