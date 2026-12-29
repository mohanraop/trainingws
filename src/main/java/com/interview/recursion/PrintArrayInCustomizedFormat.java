package com.interview.recursion;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Given (parent, child) pairs describing one or more trees, prints every tree with each level indented
 * by 5 more spaces. Builds an adjacency list (keeping input order) and runs a DFS from every root, i.e. every
 * parent which is nobody's child. Pairs may appear in any order.
 * Time complexity O(n), space complexity O(n).
 *
 * http://www.geeksforgeeks.org/custom-tree-problem/
 */
public class PrintArrayInCustomizedFormat {

    private static final int INDENT = 5;

    void print(char[][] str) {
        Map<Character, List<Character>> children = new LinkedHashMap<>();
        Set<Character> childSet = new LinkedHashSet<>();
        for (char[] pair : str) {
            children.computeIfAbsent(pair[0], k -> new ArrayList<>()).add(pair[1]);
            childSet.add(pair[1]);
        }
        for (char parent : children.keySet()) {
            if (!childSet.contains(parent)) {
                System.out.println(parent);
                Set<Character> visited = new LinkedHashSet<>();
                visited.add(parent);
                dfs(parent, INDENT, children, visited);
            }
        }
    }

    private void dfs(char node, int distance, Map<Character, List<Character>> children, Set<Character> visited) {
        for (char child : children.getOrDefault(node, List.of())) {
            if (!visited.add(child)) {
                continue; // malformed input (cycle or shared child), print each node once
            }
            System.out.println(" ".repeat(distance) + child);
            dfs(child, distance + INDENT, children, visited);
        }
    }

    public static void main(String[] args) {
        char[][] str = {{'a', 'b'}, {'a', 'c'}, {'b', 'd'}, {'c', 'f'}, {'b', 'e'}, {'x', 'y'}, {'y', 'z'}};
        PrintArrayInCustomizedFormat pac = new PrintArrayInCustomizedFormat();
        pac.print(str);
    }
}
