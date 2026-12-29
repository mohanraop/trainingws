package com.interview.array;

/**
 * Find a contiguous subarray of non-negative numbers that adds up to a given sum.
 *
 * Sliding window: grow the window to the right and shrink it from the left while its sum is too big.
 * Only valid for non-negative numbers (otherwise shrinking the window would not reduce the sum).
 *
 * Time complexity O(n)
 * Space complexity O(1)
 *
 * http://www.geeksforgeeks.org/find-subarray-with-given-sum/
 */
public class SubarrayWithGivenSum {

    /** Inclusive start and end indices of the subarray. */
    public record Pair(int start, int end) {
        @Override
        public String toString() {
            return start + " " + end;
        }
    }

    /**
     * @return indices of the first matching subarray, or null if there is none.
     */
    public Pair findSubArray(int[] input, int sum) {
        long currentSum = 0;
        int start = 0;
        for (int end = 0; end < input.length; end++) {
            currentSum += input[end];
            while (currentSum > sum && start <= end) {
                currentSum -= input[start++];
            }
            //start > end would be an empty window, which is not a subarray.
            if (currentSum == sum && start <= end) {
                return new Pair(start, end);
            }
        }
        return null;
    }

    public static void main(String[] args) {
        SubarrayWithGivenSum sgs = new SubarrayWithGivenSum();
        int[] input = {6, 3, 9, 11, 1, 3, 5};
        System.out.println(sgs.findSubArray(input, 15));
    }
}
