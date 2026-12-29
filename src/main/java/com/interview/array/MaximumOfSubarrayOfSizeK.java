package com.interview.array;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Find the maximum of every contiguous subarray (window) of size k.
 *
 * Monotonic deque: keep indices of the current window whose values are in decreasing order. The front is
 * always the maximum of the window; indices that slid out of the window are dropped from the front.
 *
 * Time complexity O(n)
 * Space complexity O(k)
 *
 * http://www.geeksforgeeks.org/maximum-of-all-subarrays-of-size-k/
 * Test cases
 * input containing neg and pos values
 * val of k is neg 0 or pos
 * val of k is larger than size of input
 * val of k is same as size of input
 */
public class MaximumOfSubarrayOfSizeK {

    public int[] maxSubArray(int[] input, int k) {
        if (k <= 0 || k > input.length) {
            throw new IllegalArgumentException("k must be in [1, " + input.length + "] but was " + k);
        }
        Deque<Integer> queue = new ArrayDeque<>();
        int[] max = new int[input.length - k + 1];
        for (int i = 0; i < input.length; i++) {
            //if index at the front is k distance from i then it is out of the window. Throw it away.
            if (!queue.isEmpty() && queue.peekFirst() <= i - k) {
                queue.pollFirst();
            }
            //smaller elements before i can never be a maximum while i is in the window.
            while (!queue.isEmpty() && input[queue.peekLast()] <= input[i]) {
                queue.pollLast();
            }
            queue.offerLast(i);
            if (i >= k - 1) {
                max[i - k + 1] = input[queue.peekFirst()];
            }
        }
        return max;
    }

    public static void main(String[] args) {
        int[] input = {8, 5, 10, 7, 9, 4, 15, 12, 90, 13};
        MaximumOfSubarrayOfSizeK msa = new MaximumOfSubarrayOfSizeK();
        System.out.println(Arrays.toString(msa.maxSubArray(input, 4)));
    }
}
