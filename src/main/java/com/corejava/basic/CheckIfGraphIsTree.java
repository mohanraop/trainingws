package com.corejava.basic;

import java.util.ArrayList;
import java.util.List;

/**
 * An undirected graph is a tree iff it is connected and has no cycle.
 * Uses one DFS from vertex 0: O(V + E) time, O(V + E) space.
 */
public class CheckIfGraphIsTree {

    static class Graph {
        private final int vertices;
        private final List<List<Integer>> adjList;

        public Graph(int vertices) {
            this.vertices = vertices;
            adjList = new ArrayList<>(vertices);
            for (int i = 0; i < vertices; i++) {
                adjList.add(new ArrayList<>());
            }
        }

        public void addEdge(int source, int destination) {
            adjList.get(source).add(destination);
            adjList.get(destination).add(source);
        }

        public boolean isTree() {
            if (vertices == 0) {
                return true;
            }
            boolean[] visited = new boolean[vertices];
            if (hasCycle(0, visited, -1)) {
                return false;
            }
            for (boolean v : visited) {
                if (!v) {
                    return false; // disconnected
                }
            }
            return true;
        }

        public void checkifTree() {
            printGraph();
            System.out.println(isTree() ? "Given Graph is Tree" : "Given Graph is not Tree");
        }

        private boolean hasCycle(int currVertex, boolean[] visited, int parent) {
            visited[currVertex] = true;
            boolean parentEdgeSkipped = false;
            for (int vertex : adjList.get(currVertex)) {
                // Skip the edge we came in on exactly once, so a duplicate (parallel) edge still counts as a cycle.
                if (vertex == parent && !parentEdgeSkipped) {
                    parentEdgeSkipped = true;
                    continue;
                }
                if (visited[vertex] || hasCycle(vertex, visited, currVertex)) {
                    return true;
                }
            }
            return false;
        }

        public void printGraph() {
            for (int i = 0; i < vertices; i++) {
                System.out.println("Vertex connected from vertex: " + i);
                StringBuilder sb = new StringBuilder();
                for (int n : adjList.get(i)) {
                    sb.append("->").append(n);
                }
                System.out.println(sb);
            }
        }
    }

    public static void main(String[] args) {
        Graph graph0 = new Graph(5);
        graph0.addEdge(0, 1);
        graph0.addEdge(0, 2);
        graph0.addEdge(0, 3);
        graph0.addEdge(3, 4);
        graph0.checkifTree(); // tree
        System.out.println("----------------------------");
        Graph graph = new Graph(5);
        graph.addEdge(1, 0);
        graph.addEdge(3, 1);
        graph.addEdge(3, 2);
        graph.addEdge(3, 4);
        graph.checkifTree(); // tree
        System.out.println("----------------------------");
        Graph graph1 = new Graph(5);
        graph1.addEdge(1, 0);
        graph1.addEdge(3, 1);
        graph1.addEdge(3, 2);
        graph1.addEdge(3, 4);
        graph1.addEdge(4, 0);
        graph1.checkifTree(); // cycle
        System.out.println("----------------------------");
        Graph graph2 = new Graph(5);
        graph2.addEdge(1, 0);
        graph2.addEdge(3, 1);
        graph2.addEdge(3, 2);
        graph2.checkifTree(); // vertex 4 unreachable
        System.out.println("----------------------------");
        Graph graph3 = new Graph(2);
        graph3.addEdge(0, 1);
        graph3.addEdge(0, 1);
        graph3.checkifTree(); // parallel edges form a cycle
    }
}
