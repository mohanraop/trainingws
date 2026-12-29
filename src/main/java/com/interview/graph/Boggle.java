package com.interview.graph;

import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * Date 03/04/2016
 * @author mohan rao
 *
 * Search for dictionary words in the board.
 * Idea is to use trie for the dictionary which keeps search
 * very efficient: the DFS walks the trie together with the board, so each step is O(1)
 * and a path is abandoned as soon as it is no longer a prefix of any word.
 * Only lowercase 'a'-'z' letters are supported.
 *
 * Time complexity - O(R * C * 4^L) worst case where L is the longest word length
 * Space complexity - O(total length of all words) for the trie
 *
 * https://leetcode.com/problems/word-search-ii/
 */
public class Boggle {

    private static final char VISITED = '#';

    public List<String> findWords(char[][] board, String[] words) {
        Trie t = new Trie();
        for (String word : words) {
            t.insert(word);
        }
        StringBuilder buff = new StringBuilder();
        Set<String> result = new LinkedHashSet<>();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board[i].length; j++) {
                findWordsUtil(board, t.root, i, j, buff, result);
            }
        }
        return new ArrayList<>(result);
    }

    private void findWordsUtil(char[][] board, TrieNode parent, int i, int j, StringBuilder buff, Set<String> result) {
        if (i < 0 || j < 0 || i >= board.length || j >= board[i].length) {
            return;
        }
        char ch = board[i][j];
        if (ch < 'a' || ch > 'z') {
            //visited cell (marked with '#') or a character the trie cannot hold
            return;
        }
        TrieNode node = parent.child[ch - 'a'];
        if (node == null) {
            //current path is not a prefix of any dictionary word
            return;
        }

        buff.append(ch);
        board[i][j] = VISITED;

        if (node.isWord) {
            result.add(buff.toString());
        }

        findWordsUtil(board, node, i + 1, j, buff, result);
        findWordsUtil(board, node, i, j + 1, buff, result);
        findWordsUtil(board, node, i, j - 1, buff, result);
        findWordsUtil(board, node, i - 1, j, buff, result);

        board[i][j] = ch;
        buff.deleteCharAt(buff.length() - 1);
    }

    static class TrieNode {
        final TrieNode[] child = new TrieNode[26];
        boolean isWord;
    }

    static class Trie {
        private final TrieNode root = new TrieNode();

        // Inserts a word into the trie. Words with characters outside 'a'-'z' are ignored.
        public void insert(String word) {
            if (!word.chars().allMatch(c -> c >= 'a' && c <= 'z')) {
                return;
            }
            TrieNode current = root;
            for (int i = 0; i < word.length(); i++) {
                int ch = word.charAt(i) - 'a';
                if (current.child[ch] == null) {
                    current.child[ch] = new TrieNode();
                }
                current = current.child[ch];
            }
            current.isWord = true;
        }

        // Returns if the word is in the trie.
        public boolean search(String word) {
            TrieNode node = find(word);
            return node != null && node.isWord;
        }

        // Returns if there is any word in the trie
        // that starts with the given prefix.
        public boolean startsWith(String prefix) {
            return find(prefix) != null;
        }

        private TrieNode find(String s) {
            TrieNode current = root;
            for (int i = 0; i < s.length() && current != null; i++) {
                int ch = s.charAt(i) - 'a';
                if (ch < 0 || ch >= 26) {
                    return null;
                }
                current = current.child[ch];
            }
            return current;
        }

        public void printTrie() {
            printTrieUtil(root);
        }

        private void printTrieUtil(TrieNode node) {
            for (int i = 0; i < node.child.length; i++) {
                if (node.child[i] != null) {
                    System.out.println((char) (i + 'a'));
                    printTrieUtil(node.child[i]);
                }
            }
        }
    }

    public static void main(String[] args) {
        char[][] board = {{'o','a','a','n'},{'e','t','a','e'},{'i','h','k','r'},{'i','f','l','v'}};
        String[] words = {"oath","pea","eat","rain"};
        Boggle boggle = new Boggle();
        boggle.findWords(board, words).forEach(System.out::println);
    }
}
