package com.interview.graph;

/**
 * Count islands of 1s in a 0/1 matrix, where cells are connected in all 8 directions (diagonals included).
 * DFS from every unvisited land cell.
 *
 * Time and space complexity - O(R * C)
 *
 * http://www.geeksforgeeks.org/find-number-of-islands/
 */
public class NumberOfIsland {

    private static final int[][] DIRECTIONS = {
            {-1, -1}, {-1, 0}, {-1, 1},
            {0, -1}, {0, 1},
            {1, -1}, {1, 0}, {1, 1}};

    public int numberOfIsland(int[][] graph){
        boolean[][] visited = new boolean[graph.length][];
        for(int i = 0; i < graph.length; i++){
            visited[i] = new boolean[graph[i].length];
        }
        int count = 0;
        for(int i = 0; i < graph.length; i++){
            for(int j = 0; j < graph[i].length; j++){
                if(!visited[i][j] && graph[i][j] == 1) {
                    count++;
                    DFS(graph, visited, i, j);
                }
            }
        }
        return count;
    }

    private void DFS(int[][] graph, boolean[][] visited, int i, int j){
        if(i < 0 || j < 0 || i >= graph.length || j >= graph[i].length || visited[i][j] || graph[i][j] != 1){
            return;
        }
        visited[i][j] = true;
        for(int[] d : DIRECTIONS){
            DFS(graph, visited, i + d[0], j + d[1]);
        }
    }

    public static void main(String[] args){

        int[][] matrix = {{1,1,0,1,0},
                          {1,0,0,1,1},
                          {0,0,0,0,0},
                          {1,0,1,0,1},
                          {1,0,0,0,0}
                        };
        NumberOfIsland island = new NumberOfIsland();
        System.out.println(island.numberOfIsland(matrix));
        System.out.println(island.numberOfIsland(new int[][]{{0,1},{1,0}}));
        System.out.println(island.numberOfIsland(new int[][]{{1,0,1}}));
    }
}
