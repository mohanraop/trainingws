package com.interview.graph;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/**
 * Date 09/25/2014
 *
 * @author mohan rao
 *         <p>
 *         Find minimum spanning tree using Kruskal's algorithm
 *         <p>
 *         Time complexity - O(ElogE)
 *         Space complexity - O(E + V)
 *         <p>
 *         References
 *         https://en.wikipedia.org/wiki/Kruskal%27s_algorithm
 */

public class KruskalMST {
    /**
     * Comparator to sort edges by weight in non decreasing order
     */
    public class EdgeComparator implements Comparator<Edge<Integer>> {
        @Override
        public int compare(Edge<Integer> edge1, Edge<Integer> edge2) {
            return Integer.compare(edge1.getWeight(), edge2.getWeight());
        }
    }

    public List<Edge<Integer>> getMST(Graph<Integer> graph) {
        //sort a copy of all edges in non decreasing order (don't reorder the graph's own edge list)
        List<Edge<Integer>> allEdges = new ArrayList<>(graph.getAllEdges());
        allEdges.sort(new EdgeComparator());
        DisjointSet disjointSet = new DisjointSet();

        //create as many disjoint sets as the total vertices
        for (Vertex<Integer> vertex : graph.getAllVertex()) {
            disjointSet.makeSet(vertex.getId());
        }

        List<Edge<Integer>> resultEdge = new ArrayList<>();

        for (Edge<Integer> edge : allEdges) {
            //union returns false when both vertices are already in the same set (edge would form a cycle);
            //otherwise the sets are merged and the edge belongs to the MST
            if (disjointSet.union(edge.getVertex1().getId(), edge.getVertex2().getId())) {
                resultEdge.add(edge);
            }
        }
        return resultEdge;
    }

    public static void main(String[] args) {
        Graph<Integer> graph = new Graph<>(false);
        graph.addEdge(1, 2, 4);
        graph.addEdge(1, 3, 1);
        graph.addEdge(2, 5, 1);
        graph.addEdge(2, 6, 3);
        graph.addEdge(2, 4, 2);
        graph.addEdge(6, 5, 2);
        graph.addEdge(6, 4, 3);
        graph.addEdge(4, 7, 2);
        graph.addEdge(3, 4, 5);
        graph.addEdge(3, 7, 8);
        KruskalMST mst = new KruskalMST();
        List<Edge<Integer>> result = mst.getMST(graph);
        for (Edge<Integer> edge : result) {
            System.out.println(edge.getVertex1() + " " + edge.getVertex2());
        }
    }
}