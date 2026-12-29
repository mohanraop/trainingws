package com.interview.geometry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

/**
 * @author mohan rao
 * Date 10/11/2107
 *
 * Convex hull or convex envelope of a set X of points in the Euclidean plane or in a Euclidean space
 * (or, more generally, in an affine space over the reals) is the smallest convex set that contains X.
 *
 * Jarvis March is finding convex or gift wrapping algorithm.
 *
 * Time complexity O(nh)
 *    n - number of points
 *    h - number of points on the boundary.
 *    Worst case O(n^2)
 *
 * Space complexity O(n)
 *
 * Reference
 * https://leetcode.com/problems/erect-the-fence/description/
 * https://en.wikipedia.org/wiki/Convex_hull
 * https://en.wikipedia.org/wiki/Gift_wrapping_algorithm
 */
public class JarvisMarchConvexHull {

    static class Point{
        final int x;
        final int y;
        Point(int x, int y){
            this.x = x;
            this.y = y;
        }

        @Override
        public String toString() {
            return "(" + x + "," + y + ")";
        }
    }

    public List<Point> findConvexHull(Point[] points) {
        if (points.length == 0) {
            return new ArrayList<>();
        }
        //first find leftmost point (lowest among ties) to start the march. Breaking ties matters: the
        //lexicographically smallest point is always a hull vertex, whereas a point in the middle of the
        //left edge would be skipped by the "farthest collinear point" rule and the march would never end.
        Point start = points[0];
        for (int i = 1; i < points.length; i++) {
            if (points[i].x < start.x || (points[i].x == start.x && points[i].y < start.y)) {
                start = points[i];
            }
        }
        Point current = start;
        //use set because this algorithm might try to insert duplicate point; linked keeps discovery order.
        Set<Point> result = new LinkedHashSet<>();
        result.add(start);
        List<Point> collinearPoints = new ArrayList<>();
        while (true) {
            Point nextTarget = points[0];
            for (int i = 1; i < points.length; i++) {
                if (points[i] == current) {
                    continue;
                }
                long val = crossProduct(current, nextTarget, points[i]);
                //if val > 0 it means points[i] is on left of current -> nextTarget. Make him the nextTarget.
                if (val > 0) {
                    nextTarget = points[i];
                    //reset collinear points because we now have a new nextTarget.
                    collinearPoints = new ArrayList<>();
                } else if (val == 0) { //if val is 0 then collinear current, nextTarget and points[i] are collinear.
                    //if its collinear point then pick the further one but add closer one to list of collinear points.
                    if (distance(current, nextTarget, points[i]) < 0) {
                        collinearPoints.add(nextTarget);
                        nextTarget = points[i];
                    } else { //just add points[i] to collinearPoints list. If nextTarget indeed is the next point on
                        //convex then all points in collinear points will be also on boundary.
                        collinearPoints.add(points[i]);
                    }
                }
                //else if val < 0 then nothing to do since points[i] is on right side of current -> nextTarget.
            }

            //add all points in collinearPoints to result.
            result.addAll(collinearPoints);
            collinearPoints = new ArrayList<>();
            //if nextTarget is same as start it means we have formed an envelope and its done.
            if (nextTarget == start) {
                break;
            }
            //add nextTarget to result and set current to nextTarget.
            result.add(nextTarget);
            current = nextTarget;
        }
        return new ArrayList<>(result);
    }

    /**
     * Returns < 0 if 'b' is closer to 'a' compared to 'c', == 0 if 'b' and 'c' are same distance from 'a'
     * or > 0 if 'c' is closer to 'a' compared to 'b'.
     */
    private int distance(Point a, Point b, Point c) {
        long y1 = (long) a.y - b.y;
        long y2 = (long) a.y - c.y;
        long x1 = (long) a.x - b.x;
        long x2 = (long) a.x - c.x;
        return Long.compare(y1 * y1 + x1 * x1, y2 * y2 + x2 * x2);
    }

    /**
     * Cross product to find where c belongs in reference to vector ab.
     * If result > 0 it means 'c' is on left of ab
     *    result == 0 it means 'a','b' and 'c' are collinear
     *    result < 0  it means 'c' is on right of ab
     */
    private long crossProduct(Point a, Point b, Point c) {
        long y1 = (long) a.y - b.y;
        long y2 = (long) a.y - c.y;
        long x1 = (long) a.x - b.x;
        long x2 = (long) a.x - c.x;
        return y2 * x1 - y1 * x2;
    }

    public static void main(String[] args) {
        int[][] input = {{1, 1}, {2, 2}, {2, 0}, {2, 4}, {3, 3}, {4, 2}};
        Point[] points = Arrays.stream(input).map(p -> new Point(p[0], p[1])).toArray(Point[]::new);
        System.out.println(new JarvisMarchConvexHull().findConvexHull(points));
    }
}
