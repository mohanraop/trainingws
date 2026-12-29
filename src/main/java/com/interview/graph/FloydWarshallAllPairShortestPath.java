package com.interview.graph;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Date 11/02/2015
 * @author mohan rao
 *
 * Floyd-Warshall Algorithm for finding all pair shortest path.
 *
 * Time complexity - O(V^3)
 * Space complexity - O(V^2)
 *
 * References
 * https://en.wikipedia.org/wiki/Floyd%E2%80%93Warshall_algorithm
 */
public class FloydWarshallAllPairShortestPath {

    static class NegativeWeightCycleException extends RuntimeException {
    }

    private static final int INF = 1000000;

    public int[][] allPairShortestPath(int[][] distanceMatrix) {
        return allPairShortestPath(distanceMatrix, new int[distanceMatrix.length][distanceMatrix.length]);
    }

    /**
     * Same as {@link #allPairShortestPath(int[][])} but also fills {@code path}, where path[i][j] is the
     * vertex just before j on the shortest path from i to j (-1 if none). Use with {@link #printPath}.
     */
    public int[][] allPairShortestPath(int[][] distanceMatrix, int[][] path) {

        int[][] distance = new int[distanceMatrix.length][distanceMatrix.length];

        for (int i=0; i < distanceMatrix.length; i++) {
            for (int j=0; j< distanceMatrix[i].length; j++){
                distance[i][j] = distanceMatrix[i][j];
                if (distanceMatrix[i][j] != INF && i != j) {
                    path[i][j] = i;
                } else {
                    path[i][j] = -1;
                }
            }
        }

        for(int k=0; k < distanceMatrix.length; k++){
            for(int i=0; i < distanceMatrix.length; i++){
                for(int j=0; j < distanceMatrix.length; j++){
                    if(distance[i][k] == INF || distance[k][j] == INF) {
                        continue;
                    }
                    if(distance[i][j] > distance[i][k] + distance[k][j]){
                        distance[i][j] = distance[i][k] + distance[k][j];
                        path[i][j] = path[k][j];
                    }
                }
            }
        }

        //look for negative weight cycle in the graph
        //if values on diagonal of distance matrix is negative
        //then there is negative weight cycle in the graph.
        for(int i = 0; i < distance.length; i++) {
            if(distance[i][i] < 0) {
                throw new NegativeWeightCycleException();
            }
        }

        return distance;
    }

    public void printPath(int[][] path, int start, int end) {
        if(start < 0 || end < 0 || start >= path.length || end >= path.length) {
            throw new IllegalArgumentException();
        }

        System.out.println("Actual path - between " + start + " " + end);
        Deque<Integer> stack = new ArrayDeque<>();
        stack.addFirst(end);
        while (true) {
            end = path[start][end];
            if(end == -1) {
                System.out.println("No path");
                return;
            }
            stack.addFirst(end);
            if(end == start) {
                break;
            }
        }

        while (!stack.isEmpty()) {
            System.out.print(stack.pollFirst() + " ");
        }

        System.out.println();
    }

    public static void main(String[] args){
        int[][] graph = {
                {0,   3,   6,   15},
                {INF, 0,  -2,   INF},
                {INF, INF, 0,   2},
                {1,   INF, INF, 0}
        };

        FloydWarshallAllPairShortestPath shortestPath = new FloydWarshallAllPairShortestPath();
        int[][] path = new int[graph.length][graph.length];
        int[][] distance = shortestPath.allPairShortestPath(graph, path);
        shortestPath.printPath(path, 3, 2);
        System.out.println("Minimum Distance matrix");
        for(int[] row : distance){
            for(int d : row){
                System.out.print(d + " ");
            }
            System.out.println();
        }
    }
}
