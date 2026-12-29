package com.interview.graph;

/**
 * Transitive closure (reachability matrix) using Warshall's algorithm.
 * Input is a distance matrix where 100 means "no edge"; result[i][j] is true if j is reachable from i.
 *
 * Time complexity - O(V^3)
 * Space complexity - O(V^2)
 *
 * http://www.geeksforgeeks.org/transitive-closure-of-a-graph/
 */
public class TransitiveClosure {

    private static final int NO_EDGE = 100;

    public boolean[][] getTransitiveClosure(int[][] graph){
        int n = graph.length;
        boolean[][] result = new boolean[n][n];

        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                result[i][j] = graph[i][j] != NO_EDGE;
            }
        }
        //k (the allowed intermediate vertex) must be the outermost loop, otherwise
        //e.g. 0->2->3->1 is missed for (0, 1)
        for(int k = 0; k < n; k++){
            for(int i = 0; i < n; i++){
                if(!result[i][k]){
                    continue;
                }
                for(int j = 0; j < n; j++){
                    result[i][j] = result[i][j] || result[k][j];
                }
            }
        }
        return result;
    }
    
    public static void main(String[] args){
        TransitiveClosure closure = new TransitiveClosure();
        int[][] graph = {{0,2,2,4,100},{100,0,100,1,100},{100,100,0,3,100},{100,100,3,0,2},{100,3,100,100,0}};
        boolean[][] result = closure.getTransitiveClosure(graph);
        for(boolean[] row : result){
            for(boolean reachable : row){
                System.out.print(reachable + " ");
            }
            System.out.println();
        }
    }
}
