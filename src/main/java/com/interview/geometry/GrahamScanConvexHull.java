package com.interview.geometry;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * @author mohan rao
 * Date 10/11/2107
 *
 * Convex hull or convex envelope of a set X of points in the Euclidean plane or in a Euclidean space
 * (or, more generally, in an affine space over the reals) is the smallest convex set that contains X.
 *
 * Graham scan finds all vertices of the convex hull ordered along its boundary.
 *
 * Time complexity O(nlogn)
 * Space complexity O(n)
 *
 * References
 * https://leetcode.com/problems/erect-the-fence/description/
 * https://en.wikipedia.org/wiki/Convex_hull
 * https://en.wikipedia.org/wiki/Graham_scan
 * https://discuss.leetcode.com/topic/89336/java-graham-scan-with-adapted-sorting-to-deal-with-collinear-points
 */
public class GrahamScanConvexHull {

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
        if (points.length < 3) {
            return new ArrayList<>(Arrays.asList(points));
        }

        //find the lowest point in the plane. If there are multiple lowest points
        //then pick the leftmost one.
        Point start = points[0];
        for (int i = 1; i < points.length; i++) {
            if (start.y > points[i].y) {
                start = points[i];
            } else if (start.y == points[i].y && start.x > points[i].x) {
                start = points[i];
            }
        }

        sortToHandleCollinear(points, start);

        // an ArrayList used as a stack (top = last element) keeps the hull in boundary order
        List<Point> stack = new ArrayList<>();
        stack.add(points[0]);
        stack.add(points[1]);
        for (int i = 2; i < points.length; i++) {
            Point top = stack.removeLast();
            //second point will always be in answer so this will never empty the stack.
            //as long as points[i] is on right of vector stack.getLast() -> top keep getting rid of top of stack.
            while (crossProduct(stack.getLast(), top, points[i]) < 0) {
                top = stack.removeLast();
            }
            stack.add(top);
            stack.add(points[i]);
        }
        return stack;
    }

    private void sortToHandleCollinear(Point[] points, Point start) {
        Arrays.sort(points, (p1, p2) -> {
            if (p1 == p2) {
                return 0;
            }
            if (p1 == start) {
                return -1;
            }
            if (p2 == start) {
                return 1;
            }
            long cp = crossProduct(start, p1, p2);
            if (cp == 0) {
                return distance(start, p1, p2);
            }
            return cp > 0 ? -1 : 1; // counter-clockwise order around start
        });

        //make sure last collinear points are in reverse order of distance.
        Point p = points[0], q = points[points.length - 1];
        int i = points.length - 2;
        while (i >= 0 && crossProduct(p, q, points[i]) == 0) {
            i--;
        }

        // reverse sort order of collinear points in the end positions
        for (int l = i + 1, h = points.length - 1; l < h; l++, h--) {
            Point tmp = points[l];
            points[l] = points[h];
            points[h] = tmp;
        }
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
        GrahamScanConvexHull grahamScanConvexHull = new GrahamScanConvexHull();
        int[][] input = new int[][] {{1,1},{2,2},{2,0},{2,4},{3,3},{4,2}};
        Point[] points = new Point[input.length];
        int index = 0;
        for (int[] i : input) {
            points[index++] = new Point(i[0], i[1]);
        }
        System.out.println(grahamScanConvexHull.findConvexHull(points));
    }
}
