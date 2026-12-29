package com.interview.array;

/**
 * Checks whether the elements of an array form a set of consecutive numbers (in any order, no duplicates).
 *
 * First checks that max - min == n - 1, then shifts every value into the range [1, n] and uses the
 * "mark visited by negating" trick to detect duplicates in O(1) extra space. The array is restored before returning.
 *
 * Time complexity O(n)
 * Space complexity O(1)
 *
 * http://www.geeksforgeeks.org/check-if-array-elements-are-consecutive/
 */
public class CheckIfArrayElementsAreConsecutive {

    public boolean areConsecutive(int[] input) {
        if (input.length == 0) {
            return true;
        }
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        for (int value : input) {
            min = Math.min(min, value);
            max = Math.max(max, value);
        }
        if ((long) max - min != input.length - 1) {
            return false;
        }
        //every value now maps to [1, n], so the sign bit is free to use as a visited marker.
        for (int i = 0; i < input.length; i++) {
            input[i] = input[i] - min + 1;
        }
        boolean consecutive = true;
        for (int i = 0; i < input.length; i++) {
            int index = Math.abs(input[i]) - 1;
            if (input[index] < 0) {
                consecutive = false;
                break;
            }
            input[index] = -input[index];
        }
        for (int i = 0; i < input.length; i++) {
            input[i] = Math.abs(input[i]) + min - 1;
        }
        return consecutive;
    }

    public static void main(String[] args) {
        CheckIfArrayElementsAreConsecutive cia = new CheckIfArrayElementsAreConsecutive();
        System.out.println(cia.areConsecutive(new int[]{76, 78, 76, 77, 73, 74}));
        System.out.println(cia.areConsecutive(new int[]{75, 78, 76, 77, 73, 74}));
        System.out.println(cia.areConsecutive(new int[]{-1, 1, 0}));
    }
}
