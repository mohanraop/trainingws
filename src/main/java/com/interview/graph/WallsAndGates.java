package com.interview.graph;

import java.util.ArrayDeque;
import java.util.Queue;

/**
 * You are given a m x n 2D grid initialized with these three possible values.
 *      -1 - A wall or an obstacle.
 *      0 - A gate.
 *      INF - Infinity means an empty room. We use the value 2^31 - 1 = 2147483647 to represent INF as
 *      you may assume that the distance to a gate is less than 2147483647.
 *
 * Fill each empty room with the distance to its nearest gate. If it is impossible to reach a gate, it should be filled with INF
 *
 * Multi-source BFS from all gates at once; a room is filled the first time BFS reaches it,
 * which is from its nearest gate.
 *
 * Time complexity O(n*m)
 * Space complexity O(n*m)
 *
 * https://leetcode.com/problems/walls-and-gates/
 */
public class WallsAndGates {
    private static final int[][] d = {{-1, 0}, {1, 0}, {0, -1}, {0, 1}};
    private static final int INF = Integer.MAX_VALUE;

    public void wallsAndGates(int[][] rooms) {
        Queue<Cell> queue = new ArrayDeque<>();
        gates(rooms, queue);

        while (!queue.isEmpty()) {
            Cell cell = queue.poll();
            addNeighbors(rooms, cell.row(), cell.col(), queue);
        }
    }

    private void addNeighbors(int[][] rooms, int row, int col, Queue<Cell> queue) {
        for (int[] d1 : d) {
            int r1 = row + d1[0];
            int c1 = col + d1[1];
            if (r1 < 0 || c1 < 0 || r1 >= rooms.length || c1 >= rooms[r1].length || rooms[r1][c1] != INF) {
                continue;
            }
            rooms[r1][c1] = 1 + rooms[row][col];
            queue.offer(new Cell(r1, c1));
        }
    }

    private void gates(int[][] rooms, Queue<Cell> queue) {
        for (int i = 0; i < rooms.length; i++) {
            for (int j = 0; j < rooms[i].length; j++) {
                if (rooms[i][j] == 0) {
                    queue.offer(new Cell(i, j));
                }
            }
        }
    }

    private record Cell(int row, int col) {
    }
}
