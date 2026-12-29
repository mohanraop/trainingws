package com.interview.graph;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Find a Hamiltonian cycle (a cycle visiting every vertex exactly once) using backtracking.
 * On success {@code result} holds the cycle, starting and ending at the same vertex.
 *
 * Time complexity - O(V!) worst case
 * Space complexity - O(V)
 */
public class HamiltonianCycle<T> {

    public boolean getHamiltonianCycle(Graph<T> graph,List<Vertex<T>> result){
        if(graph.getAllVertex().isEmpty()){
            return false;
        }
        Vertex<T> startVertex = graph.getAllVertex().iterator().next();
        Set<Vertex<T>> visited = new HashSet<>();
        return hamiltonianUtil(startVertex,startVertex,result,visited,graph.getAllVertex().size());
    }
    
    private boolean hamiltonianUtil(Vertex<T> startVertex, Vertex<T> currentVertex
            , List<Vertex<T>> result, Set<Vertex<T>> visited, int totalVertex){
        visited.add(currentVertex);
        result.add(currentVertex);
        
        for(Vertex<T> child : currentVertex.getAdjacentVertexes()){
            if(startVertex.equals(child) && totalVertex == result.size()){
                result.add(startVertex);
                return true;
            }
            if(!visited.contains(child)){
                if(hamiltonianUtil(startVertex,child,result,visited,totalVertex)){
                    return true;
                }
            }
        }
        result.removeLast();
        visited.remove(currentVertex);
        return false;
    }
    
    public static void main(String[] args){

        Graph<Integer> graph = new Graph<>(false);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(3, 5);
        graph.addEdge(5, 2);
        graph.addEdge(2, 4);
        graph.addEdge(4, 1);
        graph.addEdge(4, 5);
        
        HamiltonianCycle<Integer> hamil = new HamiltonianCycle<>();
        List<Vertex<Integer>> result = new ArrayList<>();
        boolean isHamiltonian = hamil.getHamiltonianCycle(graph, result);
        System.out.println(isHamiltonian);
        if(isHamiltonian){
            System.out.println(result);
        }
    }
}
