package com.interview.graph;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashSet;
import java.util.Set;

/**
 * Check whether a directed graph is strongly connected (Kosaraju style):
 * DFS to find the vertex that finishes last, then DFS from it in the reversed graph;
 * the graph is strongly connected iff that second DFS reaches every vertex.
 *
 * Time complexity - O(V + E)
 * Space complexity - O(V + E)
 */
public class DirectedGraphConnectivity {

    public boolean scc(Graph<Integer> graph) {
        if (graph.getAllVertex().isEmpty()) {
            return true;
        }
        Deque<Vertex<Integer>> stack = new ArrayDeque<>();
        Set<Vertex<Integer>> visited = new HashSet<>();
        for (Vertex<Integer> vertex : graph.getAllVertex()) {
            if (!visited.contains(vertex)) {
                dfsWithFinishOrder(vertex, visited, stack);
            }
        }

        //build the reversed graph, including vertices without any edge
        Graph<Integer> reverseGraph = new Graph<>(true);
        for (Vertex<Integer> vertex : graph.getAllVertex()) {
            reverseGraph.addSingleVertex(vertex.getId());
        }
        for (Edge<Integer> edge : graph.getAllEdges()) {
            reverseGraph.addEdge(edge.getVertex2().getId(), edge.getVertex1().getId(), edge.getWeight());
        }

        visited.clear();
        dfs(reverseGraph.getVertex(stack.peekFirst().getId()), visited);
        return visited.size() == reverseGraph.getAllVertex().size();
    }

    private void dfsWithFinishOrder(Vertex<Integer> vertex, Set<Vertex<Integer>> visited, Deque<Vertex<Integer>> stack) {
        visited.add(vertex);
        for (Vertex<Integer> v : vertex.getAdjacentVertexes()) {
            if (!visited.contains(v)) {
                dfsWithFinishOrder(v, visited, stack);
            }
        }
        stack.offerFirst(vertex);
    }

    private void dfs(Vertex<Integer> vertex, Set<Vertex<Integer>> visited) {
        visited.add(vertex);
        for (Vertex<Integer> v : vertex.getAdjacentVertexes()) {
            if (!visited.contains(v)) {
                dfs(v, visited);
            }
        }
    }

    public static void main(String[] args){
        Graph<Integer> graph = new Graph<>(true);
        graph.addEdge(1, 0);
        graph.addEdge(2, 1);
        graph.addEdge(0, 2);
        graph.addEdge(0, 3);
        graph.addEdge(3, 4);
        graph.addEdge(4, 2);

        DirectedGraphConnectivity scc = new DirectedGraphConnectivity();
        System.out.println(scc.scc(graph));
        graph.addSingleVertex(9);
        System.out.println(scc.scc(graph));
    }
}
