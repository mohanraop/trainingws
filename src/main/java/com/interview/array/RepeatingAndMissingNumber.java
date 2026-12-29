package com.interview.array;

/**
 * Given an unsorted array of size n with values from 1 to n, one number from the range is missing and one
 * number occurs twice. Find both.
 *
 * Mark value v as seen by negating input[v - 1]; finding an already negative slot reveals the repeating number,
 * and the slot left positive afterwards reveals the missing one. The array is restored before returning.
 *
 * Time complexity O(n)
 * Space complexity O(1)
 *
 * http://www.geeksforgeeks.org/find-a-repeating-and-a-missing-number/
 */
public class RepeatingAndMissingNumber {

    public record Pair(int repeating, int missing) {
        @Override
        public String toString() {
            return repeating + " " + missing;
        }
    }

    public Pair findNumbers(int[] input) {
        int repeating = 0;
        for (int value : input) {
            int index = Math.abs(value) - 1;
            if (input[index] < 0) {
                repeating = index + 1;
            } else {
                input[index] = -input[index];
            }
        }

        int missing = 0;
        for (int i = 0; i < input.length; i++) {
            if (input[i] < 0) {
                input[i] = -input[i];
            } else {
                missing = i + 1;
            }
        }
        return new Pair(repeating, missing);
    }

    public static void main(String[] args) {
        RepeatingAndMissingNumber rmn = new RepeatingAndMissingNumber();
        int[] input = {3, 1, 2, 4, 6, 8, 2, 7};
        System.out.println(rmn.findNumbers(input));
    }
}
