package com.interview.array;

/**
 * Created by mohan_rao on 3/10/16.
 *
 * You are given an array x of n positive numbers. You start at point (0,0) and move x[0] metres to the north,
 * then x[1] metres to the west, x[2] metres to the south, x[3] metres to the east and so on (counter-clockwise).
 * Determine whether the path crosses (or touches) itself.
 *
 * A new segment i can only hit one of the three or five segments before it, which gives three cases:
 * 1) it crosses segment i-3 (fourth line crosses the first),
 * 2) it touches segment i-4 head on (fifth line meets the first),
 * 3) it crosses segment i-5 (sixth line crosses the first).
 *
 * Time complexity O(n)
 * Space complexity O(1)
 *
 * https://leetcode.com/problems/self-crossing/
 */
public class SelfCrossing {

    public boolean isSelfCrossing(int[] x) {
        for (int i = 3; i < x.length; i++) {
            //case 1: current line crosses the line three steps back.
            if (x[i] >= x[i - 2] && x[i - 1] <= x[i - 3]) {
                return true;
            }
            //case 2: current line meets the line four steps back on the same axis.
            if (i >= 4 && x[i - 1] == x[i - 3] && x[i] + x[i - 4] >= x[i - 2]) {
                return true;
            }
            //case 3: current line crosses the line five steps back.
            if (i >= 5 && x[i - 2] >= x[i - 4] && x[i] + x[i - 4] >= x[i - 2]
                    && x[i - 1] <= x[i - 3] && x[i - 1] + x[i - 5] >= x[i - 3]) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        SelfCrossing sc = new SelfCrossing();
        System.out.println(sc.isSelfCrossing(new int[]{3, 3, 4, 2, 2}));
        System.out.println(sc.isSelfCrossing(new int[]{2, 1, 1, 2}));
        System.out.println(sc.isSelfCrossing(new int[]{2, 4, 3, 2}));
    }
}
