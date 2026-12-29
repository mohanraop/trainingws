package com.interview.tree;

import java.util.ArrayList;
import java.util.Map;
import java.util.List;
import java.util.TreeMap;

/**
 * http://www.geeksforgeeks.org/print-binary-tree-vertical-order-set-2/
 *
 * Preorder DFS recording each node under its horizontal distance in a TreeMap (so columns come out
 * sorted). Within a column nodes appear in preorder, not strictly top to bottom (see VerticalOrder for BFS).
 * Time O(n log n), space O(n).
 */
public class VerticalTreePrinting {

    public void printVertical(Node root){
        Map<Integer,List<Node>> map = new TreeMap<>();
        populateMap(root,map,0);
        printLevel(map);
    }
    
    private void printLevel(Map<Integer,List<Node>> map){
        for(List<Node> listNodes : map.values()){
            for(Node n : listNodes){
                System.out.print(n.data + " ");
            }
            System.out.println();
        }
    }
    
    private void populateMap(Node root, Map<Integer,List<Node>> map,int level){
        if(root == null){
            return;
        }
        map.computeIfAbsent(level, k -> new ArrayList<>()).add(root);
        populateMap(root.left,map,level-1);
        populateMap(root.right,map,level+1);
    }
    
    public static void main(String[] args){
        BinaryTree bt = new BinaryTree();
        Node head = null;
        head = bt.addNode(3, head);
        head = bt.addNode(-6, head);
        head = bt.addNode(-7, head);
        head = bt.addNode(2, head);
        head = bt.addNode(9, head);
        head = bt.addNode(6, head);
        head = bt.addNode(11, head);
        head = bt.addNode(13, head);
        head = bt.addNode(12, head);
        VerticalTreePrinting vtp = new VerticalTreePrinting();
        vtp.printVertical(head);
    }
}
