package com.interview.graph;

import java.util.HashSet;
import java.util.Set;

/**
 * Date 10/11/2014
 * @author mohan rao
 *
 * Given an undirected graph find cycle in this graph.
 *
 * Solution
 * This can be solved in many ways.
 * Below is the code to solve it using disjoint sets and DFS.
 *
 * Runtime for both the techniques is O(V + E) (disjoint sets: O(E * alpha(V))),
 * space is O(V).
 */
public class CycleUndirectedGraph<T> {

    public boolean hasCycleUsingDisjointSets(Graph<T> graph){
        DisjointSet disjointSet = new DisjointSet();
        
        for(Vertex<T> vertex : graph.getAllVertex()){
            disjointSet.makeSet(vertex.getId());
        }
        
        for(Edge<T> edge : graph.getAllEdges()){
            //union returns false when both endpoints are already in the same set, i.e. the edge closes a cycle
            if(!disjointSet.union(edge.getVertex1().getId(), edge.getVertex2().getId())){
                return true;
            }
        }
        return false;
    }
    
    public boolean hasCycleDFS(Graph<T> graph){
        Set<Vertex<T>> visited = new HashSet<>();
        for(Vertex<T> vertex : graph.getAllVertex()){
            if(!visited.contains(vertex) && hasCycleDFSUtil(vertex, visited, null)){
                return true;
            }
        }
        return false;
    }
    
    public boolean hasCycleDFSUtil(Vertex<T> vertex, Set<Vertex<T>> visited,Vertex<T> parent){
        visited.add(vertex);
        for(Vertex<T> adj : vertex.getAdjacentVertexes()){
            if(adj.equals(parent)){
                continue;
            }
            if(visited.contains(adj)){
                return true;
            }
            if(hasCycleDFSUtil(adj, visited, vertex)){
                return true;
            }
        }
        return false;
    }
    
    public static void main(String[] args){
        
        CycleUndirectedGraph<Integer> cycle = new CycleUndirectedGraph<>();
        Graph<Integer> graph = new Graph<>(false);
        
        graph.addEdge(0, 1);
        graph.addEdge(1, 2);
        graph.addEdge(0, 3);
        graph.addEdge(3, 4);
        graph.addEdge(4, 5);
        graph.addEdge(5, 1);
        boolean isCycle = cycle.hasCycleDFS(graph);
        System.out.println(isCycle);
        isCycle = cycle.hasCycleUsingDisjointSets(graph);
        System.out.println(isCycle);
    }
}
