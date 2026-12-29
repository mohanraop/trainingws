package com.interview.graph;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * A 2d grid map of m rows and n columns is initially filled with water. We may perform an addLand operation
 * which turns the water at position (row, col) into a land. Given a list of positions to operate,
 * count the number of islands after each addLand operation. An island is surrounded by water and is formed by
 * connecting adjacent lands horizontally or vertically. You may assume all four edges of the grid are all
 * surrounded by water.
 *
 * Union find: every new land cell starts as its own island and is unioned with each land neighbor;
 * every successful union merges two islands into one.
 *
 * Time complexity - O(k * alpha(n * m)) for k positions
 * Space complexity - O(k)
 *
 * https://leetcode.com/problems/number-of-islands-ii/
 */
public class NumberOfIslandDynamic {

    private static final int[][] DIRECTIONS = {{-1, 0}, {1, 0}, {0, 1}, {0, -1}};

    /**
     * @param n number of rows
     * @param m number of columns
     */
    public List<Integer> numIslands2(int n, int m, int[][] positions) {
        int count = 0;
        DisjointSet ds = new DisjointSet();
        Set<Integer> land = new HashSet<>();
        List<Integer> result = new ArrayList<>();
        for (int[] position : positions) {
            int row = position[0];
            int col = position[1];
            int index = row * m + col;
            //adding land to a cell that is already land changes nothing
            if (!land.add(index)) {
                result.add(count);
                continue;
            }
            ds.makeSet(index);
            count++;
            for (int[] d : DIRECTIONS) {
                int r = row + d[0];
                int c = col + d[1];
                int neighbor = r * m + c;
                if (r >= 0 && r < n && c >= 0 && c < m && land.contains(neighbor) && ds.union(index, neighbor)) {
                    count--;
                }
            }
            result.add(count);
        }
        return result;
    }

    public static void main(String[] args) {
        NumberOfIslandDynamic nd = new NumberOfIslandDynamic();
        int[][] input = {{0, 1}, {1, 2}, {2, 1}, {1, 0}, {0, 2}, {0, 0}, {1, 1}};
        System.out.println(nd.numIslands2(3, 3, input));
        System.out.println(nd.numIslands2(3, 3, new int[][]{{0, 0}, {0, 0}}));
    }
}
