package com.interview.suffixprefix;

/**
 * Ternary search tree: every node holds one character and has left (smaller), eq (next character of the
 * word) and right (larger) children. Insert and search are O(length of word + height of the tree).
 * http://www.geeksforgeeks.org/ternary-search-tree/
 */
public class TernaryTree {

    private Node root = null;

    private static class Node {
        final char data;
        boolean endOfWord;
        Node left, right, eq;

        Node(char data) {
            this.data = data;
        }
    }

    public void insert(String data) {
        if (data.isEmpty()) {
            return;
        }
        root = insert(root, data, 0);
    }

    public boolean search(String data) {
        // the empty word can never be stored
        return !data.isEmpty() && search(root, data, 0);
    }

    private boolean search(Node node, String data, int pos) {
        if (node == null) {
            return false;
        }
        char ch = data.charAt(pos);
        if (ch < node.data) {
            return search(node.left, data, pos);
        }
        if (ch > node.data) {
            return search(node.right, data, pos);
        }
        if (pos == data.length() - 1) {
            return node.endOfWord;
        }
        return search(node.eq, data, pos + 1);
    }

    private Node insert(Node node, String data, int pos) {
        char ch = data.charAt(pos);
        if (node == null) {
            node = new Node(ch);
        }
        if (ch < node.data) {
            node.left = insert(node.left, data, pos);
        } else if (ch > node.data) {
            node.right = insert(node.right, data, pos);
        } else if (pos == data.length() - 1) {
            node.endOfWord = true;
        } else {
            node.eq = insert(node.eq, data, pos + 1);
        }
        return node;
    }

    public static void main(String[] args) {
        TernaryTree tt = new TernaryTree();
        for (String word : new String[]{"cute", "as", "at", "cut", "cup", "time", "tax", "bat"}) {
            tt.insert(word);
        }
        System.out.println(tt.search("cute"));
        System.out.println(tt.search("cut"));
        System.out.println(tt.search("tax"));
        System.out.println(tt.search("as"));
        System.out.println(tt.search("abat"));
        System.out.println(tt.search("cu"));
        System.out.println(tt.search(""));
    }
}
