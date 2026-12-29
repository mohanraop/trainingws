package com.interview.number;

/**
 * Given a number as an array of digits, find the smallest number strictly greater than it whose digits are
 * strictly increasing.
 * <p>
 * Test cases :
 * 6 2 3 -> 6 7 8
 * 1 2 3 -> 1 2 4
 * 1,7,9 -> 1,8,9
 * 1,8,9 -> 2,3,4
 * 9,8,7 -> 1,2,3,4
 * 2,6   -> 2,7
 * 1,0   -> 1,2
 * <p>
 * Solution: the answer shares the longest possible prefix with the input. Try every prefix length p from the
 * longest down: the prefix input[0..p-1] must itself be strictly increasing, position p gets the smallest digit
 * that is greater than input[p] and greater than the previous digit, and the rest is filled with consecutive
 * digits. If no prefix works, the answer has one more digit: 1, 2, ..., n+1.
 * <p>
 * Time complexity O(n^2) (n is at most 9), space complexity O(n).
 * <p>
 * http://www.careercup.com/question?id=4857362737266688
 */
public class SmallestNumberGreaterThanGiveNumberIncreasingSequence {

    public int[] getNextInt(int[] input) {
        int n = input.length;
        for (int p = longestIncreasingPrefix(input); p >= 0; p--) {
            if (p == n) {
                continue; // the input itself is not strictly greater than the input
            }
            int previous = p == 0 ? 0 : input[p - 1];
            int digit = Math.max(input[p] + 1, previous + 1);
            if (digit + (n - 1 - p) <= 9) {
                int[] result = new int[n];
                System.arraycopy(input, 0, result, 0, p);
                fillRestOfArray(result, p, digit);
                return result;
            }
        }
        if (n + 1 > 9) {
            throw new IllegalArgumentException("No larger number with strictly increasing digits exists");
        }
        int[] result = new int[n + 1];
        fillRestOfArray(result, 0, 1);
        return result;
    }

    /**
     * Returns the length of the longest prefix of input whose digits are strictly increasing.
     */
    private int longestIncreasingPrefix(int[] input) {
        int length = input.length == 0 ? 0 : 1;
        while (length < input.length && input[length] > input[length - 1]) {
            length++;
        }
        return length;
    }

    private void fillRestOfArray(int[] result, int pos, int val) {
        for (int i = pos; i < result.length; i++) {
            result[i] = val++;
        }
    }

    public static void main(String[] args) {
        SmallestNumberGreaterThanGiveNumberIncreasingSequence sm = new SmallestNumberGreaterThanGiveNumberIncreasingSequence();
        int[][] inputs = {{6, 2, 3}, {1, 2, 3}, {1, 7, 9}, {1, 8, 9}, {9, 8, 7}, {2, 6}, {1, 0}};
        for (int[] input : inputs) {
            System.out.println(java.util.Arrays.toString(input) + " -> " + java.util.Arrays.toString(sm.getNextInt(input)));
        }
    }
}
