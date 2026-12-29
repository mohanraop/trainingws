package com.interview.tree;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.LinkedList;
import java.util.Queue;

/**
 * Date 03/12/2016
 * @author mohan rao
 *
 * Serialize/Deserialize a binary tree whose data is a number.
 *
 * Preorder format: every node is written as its value; a node with at least one child is followed
 * by "$" and then both children ("%" for a missing child). Level order format uses "%" for null.
 *
 *  Time complexity O(n)
 *  Space complexity O(n)
 *
 * Reference
 * https://leetcode.com/problems/serialize-and-deserialize-binary-tree/
 */
public class SerializeDeserializeBinaryTree {

    /**
     * Serialize Tree using preorder DFS
     * @param root
     * @return
     */
    public String serialize(Node root) {
        StringBuilder buff = new StringBuilder();
        serializeUtil(root, buff);
        return buff.toString();
    }

    private void serializeUtil(Node root, StringBuilder buff) {
        if (root == null) {
            buff.append("%,");
            return;
        }

        buff.append(root.data).append(",");
        if (root.left != null || root.right != null) {
            buff.append("$,");
            serializeUtil(root.left, buff);
            serializeUtil(root.right, buff);
        }
    }

    /**
     * Deserialize Tree using preorder DFS
     * @param data
     * @return
     */
    public Node deserialize(String data) {
        if (data == null || data.isEmpty()) {
            return null;
        }
        String[] input = data.split(",");
        int[] index = {0};
        return deserializeUtil(input, index);
    }

    private Node deserializeUtil(String[] input, int[] index) {
        if (index[0] >= input.length) {
            return null;
        }

        if (input[index[0]].equals("%")) {
            index[0]++;
            return null;
        }
        Node n = Node.newNode(Integer.parseInt(input[index[0]]));
        index[0]++;
        if (index[0] < input.length && input[index[0]].equals("$")) {
            index[0]++;
            n.left = deserializeUtil(input, index);
            n.right = deserializeUtil(input, index);
        }
        return n;
    }

    /**
     * Serialize tree using level order traversal.
     */
    public String serializeLevelOrder(Node root) {
        if (root == null) {
            return "";
        }

        //LinkedList because the queue has to hold null children (ArrayDeque rejects nulls)
        Queue<Node> queue = new LinkedList<>();
        queue.offer(root);
        StringBuilder buff = new StringBuilder();
        while (!queue.isEmpty()) {
            root = queue.poll();
            if (root == null) {
                buff.append("%,");
            } else {
                buff.append(root.data).append(",");
                queue.offer(root.left);
                queue.offer(root.right);
            }
        }
        for (int i = buff.length() - 1; i >= 0; i--) {
            if (buff.charAt(i) == '%' || buff.charAt(i) == ',') {
                buff.deleteCharAt(i);
            } else {
                break;
            }
        }
        return buff.toString();
    }

    /**
     * Deserialize Tree using level order traversal.
     */
    public Node deserializeLevelOrder(String data) {
        if (data == null || data.isEmpty()) {
            return null;
        }
        String[] input = data.split(",");
        Deque<Node> queue = new ArrayDeque<>();
        int index = 0;
        queue.offerFirst(Node.newNode(Integer.parseInt(input[index])));
        Node root = queue.peekFirst();
        index++;
        while (!queue.isEmpty()) {
            Node current = queue.pollFirst();
            if (index < input.length && !input[index].equals("%")) {
                current.left = Node.newNode(Integer.parseInt(input[index]));
                queue.offerLast(current.left);
            }
            index++;
            if (index < input.length && !input[index].equals("%")) {
                current.right = Node.newNode(Integer.parseInt(input[index]));
                queue.offerLast(current.right);
            }
            index++;
        }
        return root;
    }


    public static void main(String[] args) {
        SerializeDeserializeBinaryTree sd = new SerializeDeserializeBinaryTree();
        Node node = sd.deserialize("10,$,30,15,$,%,20,$,21,16,$,%,18");
        TreeTraversals tt = new TreeTraversals();
        tt.inOrder(node);
        System.out.println();
        System.out.println(sd.serialize(node));
        String serializedTree = sd.serializeLevelOrder(node);
        System.out.println(serializedTree);
        tt.inOrder(sd.deserializeLevelOrder(serializedTree));
        System.out.println();
        Node root = sd.deserializeLevelOrder("1,2");
        tt.inOrder(root);
        System.out.println();
    }
}

