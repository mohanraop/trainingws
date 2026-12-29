package com.interview.array;

/**
 * Find the minimum distance between occurrences of two numbers x and y in an array.
 *
 * Remember the last index at which x and y were seen; every new occurrence of one is compared to the
 * last occurrence of the other.
 *
 * Time complexity O(n)
 * Space complexity O(1)
 *
 * http://www.geeksforgeeks.org/find-the-minimum-distance-between-two-numbers/
 */
public class MinimumDistanceBetweenTwoNumbers {

    /**
     * @return the minimum distance, or -1 if x or y does not occur in the input.
     */
    public int minDistance(int[] input, int x, int y) {
        int lastX = -1;
        int lastY = -1;
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < input.length; i++) {
            if (input[i] == x) {
                lastX = i;
                if (lastY != -1) {
                    min = Math.min(min, i - lastY);
                }
            } else if (input[i] == y) {
                lastY = i;
                if (lastX != -1) {
                    min = Math.min(min, i - lastX);
                }
            }
        }
        return min == Integer.MAX_VALUE ? -1 : min;
    }

    public static void main(String[] args) {
        MinimumDistanceBetweenTwoNumbers mdb = new MinimumDistanceBetweenTwoNumbers();
        int[] input = {6, 4, 1, 5, 6, 9, 10, 4, 6, 6};
        System.out.println(mdb.minDistance(input, 5, 6));
        System.out.println(mdb.minDistance(new int[]{-1, 2}, -1, 2));
    }
}
