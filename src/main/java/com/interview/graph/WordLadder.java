package com.interview.graph;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * Given two words (beginWord and endWord), and a dictionary's word list, find all shortest transformation sequence(s) from beginWord to endWord, such that:
 * Only one letter can be changed at a time
 * Each intermediate word must exist in the word list
 *
 * Solution -
 * Since we have to find all paths we need care about below extra stuff on top of regular BFS
 * 1) Maintain parent of every word to recreate the path
 * 2) Maintain 2 visited. First is for level and once the entire level is done then move it to visited.
 * 3) Also since we are looking result from beginWord to endWord switch them initially and go from endWord towards beginWord.
 *
 * Time complexity - O(N * L * 26) for the BFS (N words of length L) plus the size of the output
 * Space complexity - O(N * L)
 *
 * https://leetcode.com/problems/word-ladder-ii/
 */
public class WordLadder {
    public List<List<String>> findLadders(String beginWord, String endWord, Set<String> wordList) {
        if (wordList == null || wordList.isEmpty()) {
            return List.of();
        }
        String temp = endWord;
        endWord = beginWord;
        beginWord = temp;
        Map<String, List<String>> parent = new HashMap<>();
        Queue<String> queue1 = new ArrayDeque<>();
        Set<String> visited = new HashSet<>();
        Set<String> levelVisited = new HashSet<>();
        List<List<String>> result = new ArrayList<>();
        parent.put(beginWord, null);
        queue1.offer(beginWord);
        visited.add(beginWord);
        boolean foundDestination = false;
        while (!queue1.isEmpty()) {
            while (!queue1.isEmpty()) {
                String word = queue1.poll();
                for (int i = 0; i < word.length(); i++) {
                    char[] wordArray = word.toCharArray();
                    for (char ch = 'a'; ch <= 'z'; ch++) {
                        wordArray[i] = ch;
                        String newWord = new String(wordArray);
                        if (!endWord.equals(newWord) && (!wordList.contains(newWord) || visited.contains(newWord))) {
                            continue;
                        }
                        parent.computeIfAbsent(newWord, k -> new ArrayList<>()).add(word);

                        levelVisited.add(newWord);
                        if (endWord.equals(newWord)) {
                            foundDestination = true;
                            break;
                        }
                    }
                }
            }
            if (foundDestination) {
                break;
            }
            for (String word : levelVisited) {
                queue1.offer(word);
                visited.add(word);
            }
            levelVisited.clear();
        }
        if (!foundDestination) {
            return List.of();
        }
        setParent(parent, beginWord, new ArrayList<>(), endWord, result);
        return result;
    }

    private void setParent(Map<String, List<String>> parent, String startWord, List<String> path, String currentWord,
                           List<List<String>> result) {
        path.add(currentWord);
        if (startWord.equals(currentWord)) {
            result.add(new ArrayList<>(path));
            path.removeLast();
            return;
        }
        for (String p :  parent.get(currentWord)) {
            setParent(parent, startWord, path, p, result);
        }
        path.removeLast();
    }

    public static void main(String[] args) {
        Set<String> wordSet = Set.of("hot","dot","dog","lot","log");
        WordLadder wl = new WordLadder();
        System.out.println(wl.findLadders("hit", "cog", wordSet));
    }
}
