package com.interview.graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Given n nodes labeled from 0 to n - 1 and a list of undirected edges (each edge is a pair of nodes),
 * write a function to check whether these edges make up a valid tree.
 * A tree has exactly n - 1 edges, no cycle, and every node is reachable from node 0 (checked with DFS).
 *
 * Time complexity - O(V + E)
 * Space complexity - O(V + E)
 *
 * https://leetcode.com/problems/graph-valid-tree/
 */
public class ValidTree {
    public boolean validTree(int n, int[][] edges) {
        if (n <= 1) {
            return edges.length == 0;
        }
        //a tree on n nodes always has exactly n - 1 edges
        if (edges.length != n - 1) {
            return false;
        }

        Map<Integer, List<Integer>> graph = new HashMap<>();

        for (int[] edge : edges) {
            graph.computeIfAbsent(edge[0], k -> new ArrayList<>()).add(edge[1]);
            graph.computeIfAbsent(edge[1], k -> new ArrayList<>()).add(edge[0]);
        }

        boolean[] visited = new boolean[n];
        if (isCycle(0, graph, -1, visited)) {
            return false;
        }
        for (boolean v : visited) {
            if (!v) {
                return false;
            }
        }
        return true;
    }

    boolean isCycle(int vertex, Map<Integer, List<Integer>> graph, int parent, boolean[] visited) {
        if (visited[vertex]) {
            return true;
        }
        visited[vertex] = true;
        for (int i : graph.getOrDefault(vertex, List.of())) {
            if (i == parent) {
                continue;
            }
            if (isCycle(i, graph, vertex, visited)) {
                return true;
            }
        }
        return false;
    }
}

