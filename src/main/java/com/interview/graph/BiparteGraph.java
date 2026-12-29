package com.interview.graph;

import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.Map;
import java.util.Queue;

/**
 * Check whether an undirected graph is bipartite by 2-coloring it.
 * Includes both a BFS and a DFS version; every connected component is checked.
 *
 * Time complexity - O(V + E)
 * Space complexity - O(V)
 *
 * http://www.geeksforgeeks.org/bipartite-graph/
 */
public class BiparteGraph {

    public boolean isBiparte(Graph<Integer> graph){
        //color of each visited vertex: true = red, false = blue
        Map<Vertex<Integer>, Boolean> color = new HashMap<>();
        Queue<Vertex<Integer>> queue = new ArrayDeque<>();

        for(Vertex<Integer> start : graph.getAllVertex()){
            if(color.containsKey(start)){
                continue;
            }
            color.put(start, true);
            queue.add(start);
            while(!queue.isEmpty()){
                Vertex<Integer> vertex = queue.poll();
                boolean vertexColor = color.get(vertex);
                for(Vertex<Integer> adj : vertex.getAdjacentVertexes()){
                    Boolean adjColor = color.get(adj);
                    if(adjColor == null){
                        color.put(adj, !vertexColor);
                        queue.add(adj);
                    } else if(adjColor == vertexColor){
                        return false;
                    }
                }
            }
        }
        return true;
    }

    public boolean isBiparteDFS(Graph<Integer> graph){
        Map<Vertex<Integer>, Boolean> color = new HashMap<>();
        for(Vertex<Integer> vertex : graph.getAllVertex()){
            if(!color.containsKey(vertex) && !isBiparteDFS(vertex, color, true)){
                return false;
            }
        }
        return true;
    }

    private boolean isBiparteDFS(Vertex<Integer> vertex, Map<Vertex<Integer>, Boolean> color, boolean isRed){
        Boolean existing = color.get(vertex);
        if(existing != null){
            //already colored: fine only if it has the color we wanted to give it
            return existing == isRed;
        }
        color.put(vertex, isRed);
        for(Vertex<Integer> adj : vertex.getAdjacentVertexes()){
            if(!isBiparteDFS(adj, color, !isRed)){
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args){
        Graph<Integer> graph = new Graph<>(false);
        graph.addEdge(1, 2);
        graph.addEdge(2, 5);
        graph.addEdge(1, 3);
        graph.addEdge(3, 4);
        graph.addEdge(4, 6);
        graph.addEdge(5, 6);
        graph.addEdge(7, 9);
        graph.addEdge(7, 8);
        BiparteGraph bi = new BiparteGraph();
        System.out.println(bi.isBiparteDFS(graph) + " " + bi.isBiparte(graph));
        graph.addEdge(1, 6);
        System.out.println(bi.isBiparteDFS(graph) + " " + bi.isBiparte(graph));
    }
}
