package com.interview.array;

/**
 * Date 03/24/2016
 * @author mohan rao
 *
 * A group of two or more people wants to meet and minimize the total travel distance.
 * You are given a 2D grid of values 0 or 1, where each 1 marks the home of someone in the group.
 * The distance is calculated using Manhattan Distance, where distance(p1, p2) = |p2.x - p1.x| + |p2.y - p1.y|.
 * Find the total distance that needs to be travelled to reach this meeting point.
 *
 * Rows and columns are independent, and the optimal meeting point in one dimension is the median.
 * Collecting rows in row-major order and columns in column-major order gives both lists already sorted,
 * so no sort is needed. The total distance to the median is then summed with two pointers.
 *
 * Time complexity O(m*n)
 * Space complexity O(m*n) in the worst case (one entry per person)
 *
 * https://leetcode.com/problems/best-meeting-point/
 */
public class BestMeetingPoint {
    public int minTotalDistance(int[][] grid) {
        if (grid.length == 0 || grid[0].length == 0) {
            return 0;
        }
        int rows = grid.length;
        int cols = grid[0].length;
        int[] rowPositions = new int[rows * cols];
        int[] colPositions = new int[rows * cols];
        int people = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] == 1) {
                    rowPositions[people++] = i;
                }
            }
        }
        int c = 0;
        for (int j = 0; j < cols; j++) {
            for (int i = 0; i < rows; i++) {
                if (grid[i][j] == 1) {
                    colPositions[c++] = j;
                }
            }
        }
        return distanceToMedian(rowPositions, people) + distanceToMedian(colPositions, people);
    }

    /**
     * Sum of |x - median| over the first {@code size} entries of a sorted array.
     */
    private int distanceToMedian(int[] sorted, int size) {
        int distance = 0;
        for (int low = 0, high = size - 1; low < high; low++, high--) {
            distance += sorted[high] - sorted[low];
        }
        return distance;
    }

    public static void main(String[] args) {
        BestMeetingPoint bmp = new BestMeetingPoint();
        int[][] grid = {{1, 0, 0, 0, 1}, {0, 0, 0, 0, 0}, {0, 0, 1, 0, 0}};
        System.out.println(bmp.minTotalDistance(grid));
    }
}
