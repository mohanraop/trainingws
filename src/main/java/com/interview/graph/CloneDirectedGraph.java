package com.interview.graph;

import java.util.HashMap;
import java.util.Map;

/**
 * Given a directed graph clone it in O(V + E) time.
 * Vertex ids, vertex data and edge weights are preserved.
 * Test cases
 * Graph is directed/non directed
 * Graph has 0 edges
 * Graph has cycle
 * Graph is linear
 * Graph is dense
 * Graph is sparse
 */
public class CloneDirectedGraph<T> {

    public Graph<T> clone(Graph<T> graph){
        if(graph == null){
            return null;
        }
        if(!graph.isDirected){
            throw new IllegalArgumentException("Cloning non directed graph");
        }
        //first create a copy of every vertex
        Map<Vertex<T>, Vertex<T>> cloneMap = new HashMap<>();
        for(Vertex<T> vertex : graph.getAllVertex()){
            Vertex<T> cloneVertex = new Vertex<>(vertex.getId());
            cloneVertex.setData(vertex.getData());
            cloneMap.put(vertex, cloneVertex);
        }
        //then copy every outgoing edge between the cloned vertices
        for(Vertex<T> vertex : graph.getAllVertex()){
            Vertex<T> cloneVertex = cloneMap.get(vertex);
            for(Edge<T> edge : vertex.getEdges()){
                Vertex<T> adjClone = cloneMap.get(edge.getVertex2());
                cloneVertex.addAdjacentVertex(new Edge<>(cloneVertex, adjClone, true, edge.getWeight()), adjClone);
            }
        }
        Graph<T> clonedGraph = new Graph<>(true);
        for(Vertex<T> vertex : cloneMap.values()){
            clonedGraph.addVertex(vertex);
        }
        return clonedGraph;
    }

    public static void main(String[] args){
        Graph<Integer> graph = new Graph<>(true);
        graph.addEdge(0, 3);
        graph.addEdge(0, 2);
        graph.addEdge(0, 4);
        graph.addEdge(3, 2);
        graph.addEdge(2, 0);
        graph.addEdge(4, 3);
        graph.addEdge(4, 1);
        graph.addEdge(1, 2);

        CloneDirectedGraph<Integer> cg = new CloneDirectedGraph<>();
        Graph<Integer> clonedGraph = cg.clone(graph);
        System.out.println(clonedGraph);
    }
}
