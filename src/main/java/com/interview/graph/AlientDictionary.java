package com.interview.graph;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Queue;
import java.util.Set;

/**
 * There is a new alien language which uses the latin alphabet. However, the order among letters
 * are unknown to you. You receive a list of words from the dictionary, where words are sorted
 * lexicographically by the rules of this new language. Derive the order of letters in this language.
 * Returns "" if the input is not a valid ordering (a cycle, or a word followed by its own proper prefix).
 *
 * Two solutions: DFS topological sort ({@link #alienOrder}) and BFS / Kahn's algorithm ({@link #alienOrder1}).
 *
 * Time complexity - O(C) where C is the total number of characters in all words
 * Space complexity - O(U^2) where U is the number of unique letters
 *
 * https://leetcode.com/problems/alien-dictionary/
 */
public class AlientDictionary {
    public String alienOrder(String[] words) {
        Set<Character> allCharacters = new LinkedHashSet<>();
        Map<Character, Set<Character>> graph = buildGraph(words, new HashMap<>(), allCharacters);
        if (graph == null) {
            return "";
        }
        Deque<Character> stack = new ArrayDeque<>();
        Set<Character> visited = new HashSet<>();
        Set<Character> dfs = new HashSet<>();

        for (char ch : allCharacters) {
            if (topSortUtil(ch, stack, visited, dfs, graph)) {
                return "";
            }
        }

        StringBuilder buff = new StringBuilder();
        while (!stack.isEmpty()) {
            buff.append(stack.pollFirst());
        }
        return buff.toString();
    }

    /**
     * @return true if a cycle is found
     */
    private boolean topSortUtil(char vertex, Deque<Character> stack, Set<Character> visited, Set<Character> dfs, Map<Character, Set<Character>> graph) {
        if (visited.contains(vertex)) {
            return false;
        }
        visited.add(vertex);
        dfs.add(vertex);
        for (char neighbor : graph.getOrDefault(vertex, Set.of())) {
            if (dfs.contains(neighbor) || topSortUtil(neighbor, stack, visited, dfs, graph)) {
                return true;
            }
        }
        dfs.remove(vertex);
        stack.offerFirst(vertex);
        return false;
    }

    /**
     * Builds letter -> set of letters that come after it. Fills in-degree of every letter in {@code degree}
     * (used only by the BFS solution) and every letter seen in {@code allCharacters}.
     *
     * @return the graph, or null if a word is followed by its own proper prefix (invalid ordering)
     */
    private Map<Character, Set<Character>> buildGraph(String[] words, Map<Character, Integer> degree, Set<Character> allCharacters) {
        getAllChars(words, degree, allCharacters);
        Map<Character, Set<Character>> graph = new HashMap<>();
        for (char ch : allCharacters) {
            graph.put(ch, new HashSet<>());
        }
        for (int i = 0; i < words.length - 1; i++) {
            String word = words[i];
            String nextWord = words[i + 1];
            int k = 0;
            int minLength = Math.min(word.length(), nextWord.length());
            while (k < minLength && word.charAt(k) == nextWord.charAt(k)) {
                k++;
            }
            if (k == minLength) {
                //no differing letter: only valid if word is not longer than nextWord ("abc" before "ab" is invalid)
                if (word.length() > nextWord.length()) {
                    return null;
                }
                continue;
            }
            //count in-degree once per distinct edge, otherwise duplicate edges would never reach 0 in BFS
            if (graph.get(word.charAt(k)).add(nextWord.charAt(k))) {
                degree.merge(nextWord.charAt(k), 1, Integer::sum);
            }
        }
        return graph;
    }

    private void getAllChars(String[] words, Map<Character, Integer> degree, Set<Character> allCharacters) {
        for (String word : words) {
            for (char ch : word.toCharArray()) {
                allCharacters.add(ch);
                degree.putIfAbsent(ch, 0);
            }
        }
    }

    public String alienOrder1(String[] words) {
        Map<Character, Integer> degree = new HashMap<>();
        Map<Character, Set<Character>> graph = buildGraph(words, degree, new LinkedHashSet<>());
        if (graph == null) {
            return "";
        }

        Queue<Character> zeroDegreeNodes = new ArrayDeque<>();
        for (Map.Entry<Character, Integer> entry : degree.entrySet()) {
            if (entry.getValue() == 0) {
                zeroDegreeNodes.offer(entry.getKey());
            }
        }

        StringBuilder result = new StringBuilder();
        while (!zeroDegreeNodes.isEmpty()) {
            char vertex = zeroDegreeNodes.poll();
            result.append(vertex);
            for (char neighbor : graph.get(vertex)) {
                if (degree.merge(neighbor, -1, Integer::sum) == 0) {
                    zeroDegreeNodes.offer(neighbor);
                }
            }
        }

        //letters never reaching in-degree 0 are on a cycle
        return result.length() < degree.size() ? "" : result.toString();
    }

    public static void main(String[] args) {
        AlientDictionary ad = new AlientDictionary();
        String[] words = {"wrt", "wrf", "er", "ett", "rftt"};
        System.out.println(ad.alienOrder(words) + " " + ad.alienOrder1(words));
        String[] words1 = {"za", "zb", "ca", "cb"};
        System.out.println(ad.alienOrder(words1) + " " + ad.alienOrder1(words1));
        String[] words2 = {"wrtkj", "wrt"};
        System.out.println("[" + ad.alienOrder(words2) + "] [" + ad.alienOrder1(words2) + "]");
    }
}
