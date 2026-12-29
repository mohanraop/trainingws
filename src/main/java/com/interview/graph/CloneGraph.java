package com.interview.graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * Clone an undirected graph. Each node in the graph contains a label and a list of its neighbors.
 * DFS where the label-to-clone map doubles as the visited set.
 *
 * Time complexity - O(V + E)
 * Space complexity - O(V)
 *
 * https://leetcode.com/problems/clone-graph/
 */
public class CloneGraph {

    static class UndirectedGraphNode {
        final int label;
        final List<UndirectedGraphNode> neighbors = new ArrayList<>();

        UndirectedGraphNode(int x) {
            label = x;
        }
    }

    public UndirectedGraphNode cloneGraph(UndirectedGraphNode node) {
        if (node == null) {
            return null;
        }
        return dfs(node, new HashMap<>());
    }

    private UndirectedGraphNode dfs(UndirectedGraphNode current, Map<Integer, UndirectedGraphNode> clones) {
        UndirectedGraphNode existing = clones.get(current.label);
        if (existing != null) {
            return existing;
        }
        UndirectedGraphNode clone = new UndirectedGraphNode(current.label);
        //register before recursing so cycles and self loops resolve to this clone
        clones.put(current.label, clone);
        for (UndirectedGraphNode adj : current.neighbors) {
            clone.neighbors.add(dfs(adj, clones));
        }
        return clone;
    }
}
