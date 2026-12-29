package com.interview.graph;

import java.util.Deque;
import java.util.HashMap;
import java.util.Map;

/**
 * Single source shortest path in a directed acyclic graph: relax edges of vertices in topological order.
 * Works with negative edge weights. Vertices unreachable from the start vertex are absent from the result.
 *
 * Time complexity - O(V + E)
 * Space complexity - O(V)
 *
 * http://www.geeksforgeeks.org/shortest-path-for-directed-acyclic-graphs/
 */
public class DAGShortestPathTopological<T> {

    public Map<Vertex<T>,Integer> shortestPath(Graph<T> graph,Vertex<T> startVertex){

        Map<Vertex<T>,Integer> distance = new HashMap<>();
        TopologicalSort<T> sort = new TopologicalSort<>();
        Deque<Vertex<T>> deque = sort.topSort(graph);
        distance.put(startVertex, 0);
        while(!deque.isEmpty()){
            Vertex<T> vertex = deque.poll();
            Integer vertexDistance = distance.get(vertex);
            //vertex not reachable (yet, and in topological order never will be) from start vertex
            if(vertexDistance == null){
                continue;
            }
            for(Edge<T> edge : vertex.getEdges()){
                int newDistance = vertexDistance + edge.getWeight();
                distance.merge(edge.getVertex2(), newDistance, Math::min);
            }
        }

        return distance;
    }

    public static void main(String[] args){
        Graph<Integer> graph = new Graph<>(true);
        graph.addEdge(1, 2,4);
        graph.addEdge(2, 3,3);
        graph.addEdge(2, 4,2);
        graph.addEdge(1, 3,2);
        graph.addEdge(3, 5,1);
        graph.addEdge(4, 5,5);
        graph.addEdge(5, 6,2);
        graph.addEdge(4, 7,3);

        DAGShortestPathTopological<Integer> shortestPath = new DAGShortestPathTopological<>();
        Map<Vertex<Integer>,Integer> distance = shortestPath.shortestPath(graph, graph.getVertex(1));
        System.out.println(distance);
    }
}
