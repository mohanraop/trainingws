package com.corejava.ds;

/** Builds a small BST and prints it in several orders and views. */
public class TressDisplay {
    public static void main(String[] args) {
        BSTree bt = new BSTree();
        for (int v : new int[]{10, 5, 15, 4, 6, 14, 16}) {
            bt.addVal(v);
        }
        System.out.println("pre-order:");
        bt.displayTree();
        System.out.println("in-order:");
        bt.inOrder();
        System.out.println("post-order:");
        bt.postorderIterative();
        System.out.println("height: " + bt.heightOftTree());
        System.out.println("left view:");
        bt.displayLeftView();
        System.out.println("right view:");
        bt.displayRightView();
    }
}
