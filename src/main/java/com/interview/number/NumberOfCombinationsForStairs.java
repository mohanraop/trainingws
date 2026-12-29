package com.interview.number;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * A man is walking up a set of n stairs. He can take 1, 2, ..., k steps at a time.
 * Find out how many combinations of steps he can take to reach the top of the stairs.
 * <p>
 * It is like building a Fibonacci series, but instead of looking back 2 you look back k elements:
 * ways(0) = 1, ways(i) = ways(i-1) + ... + ways(i-k). A queue holds the last k values and a running sum
 * avoids re-adding the window every step.
 * <p>
 * Time complexity O(n), space complexity O(k). The result must fit in an int.
 */
public class NumberOfCombinationsForStairs {

    /**
     * Assumption is k is always greater than or equal to 2
     */
    public int numberOfWays(int n, int k) {
        if (k < 2) {
            throw new IllegalArgumentException("k must be at least 2");
        }
        if (n < 0) {
            throw new IllegalArgumentException("n must be non-negative");
        }
        Deque<Long> window = new ArrayDeque<>();
        window.addLast(1L); // ways(0)
        long windowSum = 1;
        for (int i = 1; i <= n; i++) {
            long ways = windowSum;
            window.addLast(ways);
            windowSum = Math.addExact(windowSum, ways);
            if (window.size() > k) {
                windowSum -= window.removeFirst();
            }
        }
        return Math.toIntExact(window.getLast());
    }

    public static void main(String[] args) {
        NumberOfCombinationsForStairs noc = new NumberOfCombinationsForStairs();
        System.out.println(noc.numberOfWays(7, 4)); // 56
        System.out.println(noc.numberOfWays(5, 2)); // 8
    }
}
