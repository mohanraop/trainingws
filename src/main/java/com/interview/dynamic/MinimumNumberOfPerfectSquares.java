package com.interview.dynamic;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Queue;
import java.util.Set;

/**
 * Date 10/19/2016
 * @author mohan rao
 *
 * Given a positive integer n, find the least number of perfect square numbers (for example, 1, 4, 9, 16, ...) which sum to n.
 * For example, given n = 12, return 3 because 12 = 4 + 4 + 4; given n = 13, return 2 because 13 = 4 + 9.
 *
 * Solution 1 - Using DP similar to coin change problem with infinite supply. Time O(n * sqrt(n)), space O(n).
 * Solution 2 - Using a BFS. Put all perfect squares in queue. Then considering each as a node try adding
 * another perfect square and see if we can get n. Keep doing this in BFS fashion till you hit the number.
 * Only sums <= n are ever enqueued, so time O(n * sqrt(n)), space O(n).
 *
 * https://leetcode.com/problems/perfect-squares/
 */
public class MinimumNumberOfPerfectSquares {

    public int numSquaresUsingDP(int n) {
        if (n <= 0) {
            return 0;
        }
        int[] T = new int[n + 1];

        for (int i = 1; i < T.length; i++) {
            T[i] = Integer.MAX_VALUE;
            for (int j = 1; j * j <= i; j++) {
                T[i] = Math.min(T[i], T[i - j * j] + 1);
            }
        }
        return T[n];
    }

    public int numSquaresUsingBFS(int n) {
        if (n <= 0) {
            return 0;
        }
        List<Integer> perfectSquares = new ArrayList<>();
        Queue<Integer> queue = new ArrayDeque<>();
        Set<Integer> visited = new HashSet<>();
        for (int i = 1; i * i <= n; i++) {
            int square = i * i;
            if (square == n) {
                return 1;
            }
            perfectSquares.add(square);
            queue.offer(square);
            visited.add(square);
        }
        int distance = 1;
        while (!queue.isEmpty()) {
            int size = queue.size();
            distance++;
            for (int j = 0; j < size; j++) {
                int node = queue.poll();
                for (int square : perfectSquares) {
                    int sum = node + square;
                    if (sum == n) {
                        return distance;
                    }
                    //squares are in increasing order, so every later sum is also too big
                    if (sum > n) {
                        break;
                    }
                    if (visited.add(sum)) {
                        queue.offer(sum);
                    }
                }
            }
        }
        return distance; //unreachable: every n is a sum of at most 4 squares
    }

    public static void main(String[] args) {
        MinimumNumberOfPerfectSquares mps = new MinimumNumberOfPerfectSquares();
        for (int n : new int[]{12, 13, 7, 100}) {
            System.out.println(n + " -> " + mps.numSquaresUsingDP(n) + " " + mps.numSquaresUsingBFS(n));
        }
    }
}
