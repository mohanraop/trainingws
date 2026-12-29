package com.interview.graph;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * http://www.careercup.com/question?id=5988741646647296
 * Given an undirected graph find number of triangles in this graph.
 *
 * For every edge (u, v) with id(u) &lt; id(v), every common neighbor w with id(w) &gt; id(v) closes a triangle.
 * Ordering the three vertices by id makes sure each triangle is counted exactly once.
 * (A DFS that only checks the parent of a back edge misses triangles.)
 *
 * Time complexity - O(E * d) where d is the maximum degree
 * Space complexity - O(V + E)
 */
public class NumberofTriangles {

    public int countTriangles(Graph<Integer> graph){
        //adjacency sets give O(1) "is neighbor" checks and ignore duplicate edges
        Map<Vertex<Integer>, Set<Vertex<Integer>>> neighbors = new HashMap<>();
        for(Vertex<Integer> vertex : graph.getAllVertex()){
            neighbors.put(vertex, new HashSet<>(vertex.getAdjacentVertexes()));
        }

        int count = 0;
        for(Vertex<Integer> u : graph.getAllVertex()){
            for(Vertex<Integer> v : neighbors.get(u)){
                if(v.getId() <= u.getId()){
                    continue;
                }
                for(Vertex<Integer> w : neighbors.get(v)){
                    if(w.getId() > v.getId() && neighbors.get(u).contains(w)){
                        count++;
                    }
                }
            }
        }
        return count;
    }

    public static void main(String[] args){
        Graph<Integer> graph = new Graph<>(false);
        graph.addEdge(0, 1);
        graph.addEdge(0, 2);
        graph.addEdge(1, 2);
        graph.addEdge(2, 3);
        graph.addEdge(1, 3);
        graph.addEdge(3, 4);
        graph.addEdge(0, 4);
        graph.addEdge(0,3);
        NumberofTriangles not = new NumberofTriangles();
        System.out.println(not.countTriangles(graph));
    }
}
