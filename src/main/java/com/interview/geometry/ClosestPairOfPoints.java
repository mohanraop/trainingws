package com.interview.geometry;

import java.util.Arrays;
import java.util.Comparator;

/**
 * http://www.geeksforgeeks.org/closest-pair-of-points-onlogn-implementation/
 * https://www.youtube.com/watch?v=_pSl90jq-m0 another good explanation
 * Given coordinates of points find closest pair points distance.
 *
 * Test cases:
 * Number of points should be more than 1
 * Test along positive and negative axis
 *
 * The way it works is
 * 1) Sort by x coordinate
 * 2) Recursively divide into two halves.
 * 3) Find min distance between points in each half. Say this distance is d.
 * 4) Find points which are in either half and closer than d to the dividing line. Sorted by y, each such point only
 * needs comparing with the next 7 points, because at most 8 points with pairwise distance >= d fit in the
 * d x 2d rectangle above it.
 * Each recursive call also merge-sorts its range by y, so step 4 needs no extra sort: O(n log n) time, O(n) space.
 * @author tusrao
 */
class Point {
    final int x;
    final int y;

    Point(int x, int y) {
        this.x = x;
        this.y = y;
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}

class XCoordinatorSorter implements Comparator<Point> {
    @Override
    public int compare(Point o1, Point o2) {
        return Integer.compare(o1.x, o2.x);
    }
}

class YCoordinatorSorter implements Comparator<Point> {
    @Override
    public int compare(Point o1, Point o2) {
        return Integer.compare(o1.y, o2.y);
    }
}

public class ClosestPairOfPoints {

    private static final int SIZE = 7;
    private static final YCoordinatorSorter BY_Y = new YCoordinatorSorter();

    public double closestPairOfPoints(Point[] points) {
        if (points.length < 2) {
            throw new IllegalArgumentException("need at least two points");
        }
        Point[] px = points.clone();
        Arrays.sort(px, new XCoordinatorSorter());
        long minDistance = closestPairOfPoints(px, 0, px.length - 1, new Point[px.length]);
        return Math.sqrt(minDistance);
    }

    /**
     * Returns the minimum squared distance in px[start..end] (sorted by x on entry) and leaves that range
     * sorted by y on exit.
     */
    private long closestPairOfPoints(Point[] px, int start, int end, Point[] aux) {
        if (end - start < 3) {
            long d = computeMinDistance(px, start, end);
            Arrays.sort(px, start, end + 1, BY_Y);
            return d;
        }
        int mid = start + (end - start) / 2;
        int midX = px[mid].x; // read before the recursive calls re-sort the halves by y
        long d = Math.min(closestPairOfPoints(px, start, mid, aux),
                closestPairOfPoints(px, mid + 1, end, aux));
        mergeByY(px, start, mid, end, aux);

        // strip: points whose horizontal distance to the dividing line is below sqrt(d), already in y order
        int stripSize = 0;
        for (int i = start; i <= end; i++) {
            long dx = (long) px[i].x - midX;
            if (dx * dx < d) {
                aux[stripSize++] = px[i];
            }
        }
        return Math.min(d, closest(aux, stripSize, d));
    }

    private long closest(Point[] strip, int size, long d) {
        long minDistance = d;
        for (int i = 0; i < size; i++) {
            for (int j = i + 1; j <= i + SIZE && j < size; j++) {
                long dy = (long) strip[j].y - strip[i].y;
                if (dy * dy >= minDistance) {
                    break; // later points are even further away vertically
                }
                minDistance = Math.min(minDistance, distance(strip[i], strip[j]));
            }
        }
        return minDistance;
    }

    private void mergeByY(Point[] px, int start, int mid, int end, Point[] aux) {
        System.arraycopy(px, start, aux, start, end - start + 1);
        int i = start, j = mid + 1, k = start;
        while (i <= mid && j <= end) {
            px[k++] = aux[i].y <= aux[j].y ? aux[i++] : aux[j++];
        }
        while (i <= mid) {
            px[k++] = aux[i++];
        }
        while (j <= end) {
            px[k++] = aux[j++];
        }
    }

    /** Squared distance in long arithmetic so large coordinates cannot overflow. */
    private long distance(Point p1, Point p2) {
        long dx = (long) p1.x - p2.x;
        long dy = (long) p1.y - p2.y;
        return dx * dx + dy * dy;
    }

    private long computeMinDistance(Point[] points, int start, int end) {
        long min = Long.MAX_VALUE;
        for (int i = start; i <= end; i++) {
            for (int j = i + 1; j <= end; j++) {
                min = Math.min(min, distance(points[i], points[j]));
            }
        }
        return min;
    }

    public static void main(String[] args) {
        ClosestPairOfPoints cpp = new ClosestPairOfPoints();
        Point[] points = {new Point(6, 2), new Point(4, 6), new Point(5, 4), new Point(-8, 2), new Point(0, 2)};
        System.out.println(cpp.closestPairOfPoints(points)); // 2.236... between (6,2) and (5,4)
        Point[] eight = {new Point(0, 0), new Point(10, 10), new Point(20, 0), new Point(30, 10),
                new Point(40, 0), new Point(50, 10), new Point(24, 40), new Point(26, 41)};
        System.out.println(cpp.closestPairOfPoints(eight)); // 2.236... between (24,40) and (26,41)
    }
}
