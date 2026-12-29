package com.interview.geometry;

import java.util.HashMap;
import java.util.Map;

/**
 * Date 03/21/2016
 * @author mohan rao
 *
 * Given n points on a 2D plane, find the maximum number of points that lie on the same straight line.
 *
 * Time complexity O(n^2) 
 * Space complexity O(n)
 *
 * https://leetcode.com/problems/max-points-on-a-line/
 */
public class MaximumPointsOnSameLine {

    static class Point {
        int x;
        int y;
        Point() { x = 0; y = 0; }
        Point(int a, int b) { x = a; y = b; }
    }

    /** Reduced slope dy/dx with dx > 0, so equal slopes always produce equal pairs. */
    record Pair(long a, long b) {
    }

    public int maxPoints(Point[] points) {
        int result = 0;
        for (int i = 0; i < points.length; i++) {
            Map<Pair, Integer> map = new HashMap<>();
            int verticalLine = 1;
            int onePointMax = 1;
            int samePoint = 0;
            for (int j = i + 1; j < points.length; j++) {
                //same point repeated again. Just increment samePoint count
                if (points[i].x == points[j].x && points[i].y == points[j].y) {
                    samePoint++;
                } else if (points[i].x == points[j].x) { //vertical line
                    verticalLine++;
                    onePointMax = Math.max(onePointMax, verticalLine);
                } else {
                    long dy = (long) points[i].y - points[j].y;
                    long dx = (long) points[i].x - points[j].x;
                    if (dx < 0) { // normalise the sign so (1,-2) and (-1,2) are the same slope
                        dx = -dx;
                        dy = -dy;
                    }
                    long gcd = gcd(Math.abs(dy), dx);
                    int count = map.merge(new Pair(dy / gcd, dx / gcd), 2, (old, two) -> old + 1);
                    onePointMax = Math.max(onePointMax, count);
                }
            }
            result = Math.max(result, onePointMax + samePoint);
        }
        return result;
    }

    long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    public static void main(String[] args) {
        Point[] points = {new Point(1, 1), new Point(3, 2), new Point(5, 3), new Point(4, 1),
                new Point(2, 3), new Point(1, 4)};
        System.out.println(new MaximumPointsOnSameLine().maxPoints(points)); // 4
    }
}
