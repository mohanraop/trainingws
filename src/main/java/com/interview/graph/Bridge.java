package com.interview.graph;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Find all bridges (edges whose removal disconnects the graph) in an undirected graph using
 * DFS discovery times and low-link values (Tarjan's bridge-finding algorithm).
 * An edge (u, v) where v is a DFS child of u is a bridge iff discovery[u] &lt; low[v].
 *
 * Time complexity - O(V + E)
 * Space complexity - O(V)
 *
 * http://www.geeksforgeeks.org/bridge-in-a-graph/
 */
public class Bridge<T> {

    private int time;

    public Set<Edge<T>> getBridge(Graph<T> graph) {
        time = 0;
        Set<Edge<T>> result = new HashSet<>();
        Map<Vertex<T>, Integer> discovery = new HashMap<>();
        Map<Vertex<T>, Integer> low = new HashMap<>();
        Map<Vertex<T>, Vertex<T>> parent = new HashMap<>();
        Set<Vertex<T>> visited = new HashSet<>();

        for (Vertex<T> vertex : graph.getAllVertex()) {
            if (!visited.contains(vertex)) {
                bridgeUtil(vertex, result, discovery, low, parent, visited);
            }
        }
        return result;
    }

    private void bridgeUtil(Vertex<T> vertex, Set<Edge<T>> result, Map<Vertex<T>, Integer> discovery,
            Map<Vertex<T>, Integer> low, Map<Vertex<T>, Vertex<T>> parent, Set<Vertex<T>> visited) {
        visited.add(vertex);
        discovery.put(vertex, time);
        low.put(vertex, time);
        time++;
        for (Vertex<T> child : vertex.getAdjacentVertexes()) {
            if (!visited.contains(child)) {
                parent.put(child, vertex);
                bridgeUtil(child, result, discovery, low, parent, visited);

                if (discovery.get(vertex) < low.get(child)) {
                    result.add(new Edge<>(vertex, child));
                }
                //low[vertex] = min(low[vertex], low[child]); must not discard what earlier back edges found
                low.merge(vertex, low.get(child), Math::min);
            } else if (!child.equals(parent.get(vertex))) {
                //back edge: low[vertex] = min(low[vertex], discovery[child])
                low.merge(vertex, discovery.get(child), Math::min);
            }
        }
    }

    public static void main(String[] args) {
        Graph<Integer> graph = new Graph<>(false);
        graph.addEdge(2, 1);
        graph.addEdge(3, 1);
        graph.addEdge(1, 4);
        graph.addEdge(4, 5);
        graph.addEdge(5, 1);
        Bridge<Integer> bridge = new Bridge<>();
        System.out.println(bridge.getBridge(graph));

        //triangle 1-2-3 with tail 3-4: only 3-4 is a bridge
        Graph<Integer> graph2 = new Graph<>(false);
        graph2.addEdge(1, 2);
        graph2.addEdge(2, 3);
        graph2.addEdge(3, 1);
        graph2.addEdge(3, 4);
        System.out.println(bridge.getBridge(graph2));
    }
}
