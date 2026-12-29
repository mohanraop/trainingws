package com.interview.multiarray;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

/**
 * Date 03/25/2016
 * @author mohan rao
 *
 * Shortest Distance from All Buildings
 * BFS from every building (1), accumulating for each empty cell (0) how many buildings reach it and the
 * total distance. Answer: the minimum total among cells reached by all buildings, or -1.
 * Time O(B * rows * cols) for B buildings, space O(rows * cols).
 * https://leetcode.com/problems/shortest-distance-from-all-buildings/
 */
public class ShortestDistanceFromAllBuildings {
    private record Point(int x, int y, int dist) {
    }

    public int shortestDistance(int[][] grid) {
        if (grid.length == 0 || grid[0].length == 0) {
            return -1;
        }
        int totalBuild = 0;
        int[][] reach = new int[grid.length][grid[0].length];
        int[][] distance = new int[grid.length][grid[0].length];
        for(int i = 0; i < grid.length; i++) {
            for(int j = 0; j < grid[0].length; j++) {
                if(grid[i][j] == 1) {
                    Queue<Point> queue = new ArrayDeque<>();
                    queue.offer(new Point(i, j, 0));
                    totalBuild++;
                    boolean[][] visited = new boolean[grid.length][grid[0].length];
                    while (!queue.isEmpty()) {
                        List<Point> neighbors = getNeighbors(queue.poll(), grid, visited, grid.length, grid[0].length);
                        for (Point neigh : neighbors) {
                            visited[neigh.x()][neigh.y()] = true;
                            reach[neigh.x()][neigh.y()]++;
                            distance[neigh.x()][neigh.y()] += neigh.dist();
                            queue.offer(neigh);
                        }
                    }
                }
            }
        }

        int min = Integer.MAX_VALUE;
        for (int i = 0; i < reach.length; i++) {
            for (int j = 0; j < reach[0].length; j++) {
                if (reach[i][j] == totalBuild) {
                    min = Math.min(min, distance[i][j]);
                }
            }
        }

        return min == Integer.MAX_VALUE ? -1 : min;
    }

    private List<Point> getNeighbors(Point p, int[][] grid, boolean[][] visited, int n, int m) {
        List<Point> resultList = new ArrayList<>();
        if(p.x() > 0 && grid[p.x() -1][p.y()] == 0 && !visited[p.x() - 1][p.y()])
            resultList.add(new Point(p.x() -1, p.y(), p.dist() + 1));
        if(p.x() < n - 1 && grid[p.x() + 1][p.y()] == 0 && !visited[p.x() + 1][p.y()])
            resultList.add(new Point(p.x() + 1, p.y(), p.dist() + 1));
        if(p.y() > 0 && grid[p.x()][p.y() - 1] == 0 && !visited[p.x()][p.y() - 1])
            resultList.add(new Point(p.x(), p.y() - 1, p.dist() + 1));
        if(p.y() < m - 1 && grid[p.x()][p.y() + 1] == 0 && !visited[p.x()][p.y() + 1])
            resultList.add(new Point(p.x(), p.y() + 1, p.dist() + 1));

        return resultList;
    }

    public static void main(String[] args) {
        int[][] grid = {{1,1,1,1,1,0},{0,0,0,0,0,1},{0,1,1,0,0,1},{1,0,0,1,0,1},{1,0,1,0,0,1},{1,0,0,0,0,1},{0,1,1,1,1,0}};
        ShortestDistanceFromAllBuildings shortestDistanceFromAllBuildings = new ShortestDistanceFromAllBuildings();
        System.out.println(shortestDistanceFromAllBuildings.shortestDistance(grid));
    }

}
