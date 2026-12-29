package com.interview.array;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Return the length of the shortest non-empty contiguous subarray with sum at least K, or -1 if there is none.
 * The array may contain negative numbers, so a plain sliding window does not work.
 *
 * Monotonic deque over prefix sums: keep candidate start indices with increasing prefix sums.
 * - While prefix[i] - prefix[front] &gt;= K, front is the best start for i and can never do better later: pop it.
 * - A start whose prefix sum is &gt;= prefix[i] is never better than i (later start, smaller sum): pop it from the back.
 *
 * Time complexity O(n)
 * Space complexity O(n)
 *
 * https://leetcode.com/problems/shortest-subarray-with-sum-at-least-k/description/
 */
public class SmallestSubarrayWithAtleastKSum {

    public int shortestSubarray(int[] A, int K) {
        long[] prefix = new long[A.length + 1];
        for (int i = 0; i < A.length; i++) {
            prefix[i + 1] = prefix[i] + A[i];
        }

        int min = Integer.MAX_VALUE;
        Deque<Integer> starts = new ArrayDeque<>();
        for (int i = 0; i < prefix.length; i++) {
            while (!starts.isEmpty() && prefix[i] - prefix[starts.peekFirst()] >= K) {
                min = Math.min(min, i - starts.pollFirst());
            }
            while (!starts.isEmpty() && prefix[starts.peekLast()] >= prefix[i]) {
                starts.pollLast();
            }
            starts.offerLast(i);
        }
        return min == Integer.MAX_VALUE ? -1 : min;
    }

    public static void main(String[] args) {
        int[] input = {1, 3, -1, -4, -2, 3, 4, -5, -1, 8};
        SmallestSubarrayWithAtleastKSum ss = new SmallestSubarrayWithAtleastKSum();
        System.out.println(ss.shortestSubarray(input, 8));
    }
}
