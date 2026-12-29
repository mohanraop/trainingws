package com.interview.multiarray;

/**
 * http://www.careercup.com/question?id=6685828805820416
 * Each cell holds the coordinates of the next cell to move to; exactly one cell should be null (the end).
 * Starting at (0, 0), check whether following the pointers visits every cell exactly once and ends at the
 * null cell. O(rows * cols) time and space.
 *
 * Test Edge cases
 * Values in cell should be in range of 2D array.
 */
class Cell {
    final int x;
    final int y;

    Cell(int x, int y) {
        this.x = x;
        this.y = y;
    }
}

public class MoveCellPerCellValue {

    public boolean isAllCellTraversed(Cell[][] grid) {
        int total = grid.length * grid[0].length;
        if (grid[0][0] == null) {
            // the walk ends immediately, which is only a full traversal of a 1x1 grid
            return total == 1;
        }
        boolean[][] visited = new boolean[grid.length][grid[0].length];
        visited[0][0] = true;
        int x = grid[0][0].x;
        int y = grid[0][0].y;
        // cells 2 .. total-1 must be non null and unvisited; the total-th cell must be the null one
        for (int step = 2; step < total; step++) {
            if (grid[x][y] == null || visited[x][y]) {
                return false;
            }
            visited[x][y] = true;
            Cell next = grid[x][y];
            x = next.x;
            y = next.y;
        }
        return grid[x][y] == null;
    }

    public static void main(String[] args) {
        Cell[][] cell = new Cell[3][2];
        cell[0][0] = new Cell(0, 1);
        cell[0][1] = new Cell(2, 0);
        cell[1][0] = null;
        cell[1][1] = new Cell(1, 0);
        cell[2][0] = new Cell(2, 1);
        cell[2][1] = new Cell(1, 1);
        MoveCellPerCellValue mcp = new MoveCellPerCellValue();
        System.out.println(mcp.isAllCellTraversed(cell));
    }
}
