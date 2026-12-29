package com.interview.array;

import java.util.Arrays;

/**
 * Count the number of triangles that can be formed from the values of an unsorted array (used as side lengths).
 *
 * Sort the array. For every pair (i, j) with i &lt; j, every k after j with input[k] &lt; input[i] + input[j] forms a
 * triangle. Since input[i] + input[j] only grows with j, the pointer k never moves back, giving O(n^2) in total.
 * Sides of length zero (or less) can never form a triangle and are skipped.
 *
 * Time complexity O(n^2)
 * Space complexity O(1) (the input is sorted in place)
 *
 * http://www.geeksforgeeks.org/find-number-of-triangles-possible/
 */
public class NumberOfTrianglesInUnsortedArray {

    public int numberOfTriangles(int[] input) {
        Arrays.sort(input);

        int count = 0;
        for (int i = 0; i < input.length - 2; i++) {
            if (input[i] <= 0) {
                continue;
            }
            int k = i + 2;
            for (int j = i + 1; j < input.length - 1; j++) {
                k = Math.max(k, j + 1);
                while (k < input.length && (long) input[i] + input[j] > input[k]) {
                    k++;
                }
                count += k - j - 1;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        int[] input = {3, 4, 5, 6, 8, 9, 15};
        NumberOfTrianglesInUnsortedArray not = new NumberOfTrianglesInUnsortedArray();
        System.out.println(not.numberOfTriangles(input));
    }
}
