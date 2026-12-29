package com.interview.graph;

import java.util.HashSet;
import java.util.Set;

/**
 * Check whether an undirected graph has an Eulerian circuit (all non-zero degree vertices connected and
 * every degree even) or an Eulerian path (exactly two vertices of odd degree).
 *
 * Time complexity - O(V + E)
 * Space complexity - O(V)
 */
public class EulerianPathAndCircuit<T> {

    public enum Eulerian{
        NOT_EULERIAN,
        EULERIAN,
        SEMIEULERIAN
    }
    
    private boolean isConnected(Graph<T> graph){
        
        Vertex<T> startVertex = null;
        
        for(Vertex<T> vertex : graph.getAllVertex()){
            if(vertex.getDegree() != 0){
                startVertex = vertex;
                break;
            }
        }
        
        if(startVertex == null){
            return true;
        }
        
        Set<Vertex<T>> visited = new HashSet<>();
        dfs(startVertex, visited);

        for(Vertex<T> testVertex : graph.getAllVertex()){
            if(testVertex.getDegree()!= 0 && !visited.contains(testVertex)){
                return false;
            }
        }
        return true;
        
    }
    
    private void dfs(Vertex<T> startVertex, Set<Vertex<T>> visited){
        visited.add(startVertex);
        for(Vertex<T> child : startVertex.getAdjacentVertexes()){
            if(!visited.contains(child)){
                dfs(child, visited);
            }
        }
    }
    
    public Eulerian isEulerian(Graph<T> graph){
        
        if(!isConnected(graph)){
            return Eulerian.NOT_EULERIAN;
        }

        int odd = 0;
        for(Vertex<T> vertex : graph.getAllVertex()){
            if(vertex.getDegree() % 2 != 0){
                odd++;
            }
        }
        
        if(odd > 2){
            return Eulerian.NOT_EULERIAN;
        }
        
        return odd == 0 ? Eulerian.EULERIAN : Eulerian.SEMIEULERIAN; 
    }
    
    
    public static void main(String[] args){
        
        Graph<Integer> graph = new Graph<>(false);
        graph.addSingleVertex(1);
        graph.addSingleVertex(2);
        graph.addSingleVertex(3);
        graph.addEdge(4, 5);
        graph.addEdge(6, 4);
        graph.addEdge(5,6);
        
        EulerianPathAndCircuit<Integer> eulerian = new EulerianPathAndCircuit<>();
        Eulerian result = eulerian.isEulerian(graph);
        System.out.println(result);
    }
}
