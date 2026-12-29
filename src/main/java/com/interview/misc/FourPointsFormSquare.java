package com.interview.misc;

record Cordinate(int x, int y) {
}

/**
 * Given four points in any order determine if they form a square.
 * <p>
 * From the first point, two of the other three points must be at the same (non-zero) distance len and the
 * third, the opposite corner, at distance 2 * len (squared distances). The opposite corner must also be at
 * distance len from the two side points, and the two side points must be a diagonal apart.
 * <p>
 * Test cases
 * Less than or more than 4 points in input
 * Points could be in any quadrants e.g. neg and pos allowed
 * Duplicate points
 */
public class FourPointsFormSquare {

    public boolean isSquare(Cordinate[] cordinates) {
        if (cordinates == null || cordinates.length != 4) {
            return false;
        }
        Cordinate startPoint = cordinates[0];
        long a1 = distanceSquare(startPoint, cordinates[1]);
        long a2 = distanceSquare(startPoint, cordinates[2]);
        long a3 = distanceSquare(startPoint, cordinates[3]);

        if (a1 == a2) { //then 0,3 is diagonal
            return compare(cordinates[3], cordinates[1], cordinates[2], a1, a3);
        } else if (a1 == a3) {
            return compare(cordinates[2], cordinates[1], cordinates[3], a1, a2);
        } else if (a2 == a3) {
            return compare(cordinates[1], cordinates[2], cordinates[3], a2, a1);
        } else {
            return false;
        }
    }

    private boolean compare(Cordinate opposite, Cordinate point1, Cordinate point2, long len, long diag) {
        return len > 0
                && 2 * len == diag
                && distanceSquare(opposite, point1) == len
                && distanceSquare(opposite, point2) == len
                && distanceSquare(point1, point2) == diag;
    }

    private long distanceSquare(Cordinate c1, Cordinate c2) {
        long dx = (long) c1.x() - c2.x();
        long dy = (long) c1.y() - c2.y();
        return dx * dx + dy * dy;
    }

    public static void main(String[] args) {
        FourPointsFormSquare fpf = new FourPointsFormSquare();
        Cordinate[] square = {new Cordinate(2, 2), new Cordinate(6, 2), new Cordinate(2, -2), new Cordinate(6, -2)};
        System.out.println(fpf.isSquare(square)); // true
        Cordinate[] samePoint = {new Cordinate(1, 1), new Cordinate(1, 1), new Cordinate(1, 1), new Cordinate(1, 1)};
        System.out.println(fpf.isSquare(samePoint)); // false
        Cordinate[] duplicate = {new Cordinate(0, 0), new Cordinate(1, 1), new Cordinate(1, 1), new Cordinate(2, 0)};
        System.out.println(fpf.isSquare(duplicate)); // false
    }
}
