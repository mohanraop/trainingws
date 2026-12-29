package com.interview.dynamic;

import java.util.PriorityQueue;

/**
 * Date 03/08/2016
 * @author mohan rao
 *
 * Find nth ugly number (only prime factors 2, 3, 5), and the nth super ugly number for a given prime list.
 * ugly: three pointer DP, time O(n), space O(n).
 * nthSuperUglyNumber1: heap of one pointer per prime, time O(n log k), space O(n + k).
 *
 * https://leetcode.com/problems/ugly-number-ii/
 * https://leetcode.com/problems/super-ugly-number/
 * http://www.geeksforgeeks.org/ugly-numbers/
 */
public class UglyNumbers {

    /**
     * Heap entry: the next multiple primes[inputIndex] * val[index] that prime can contribute.
     */
    static class Node implements Comparable<Node> {
        final int inputIndex;
        int index;
        int val;

        Node(int inputIndex, int index, int val) {
            this.index = index;
            this.val = val;
            this.inputIndex = inputIndex;
        }

        @Override
        public int compareTo(Node other) {
            return Integer.compare(this.val, other.val);
        }
    }

    public int nthSuperUglyNumber1(int n, int[] primes) {
        if (n <= 0) {
            throw new IllegalArgumentException("n must be positive: " + n);
        }
        PriorityQueue<Node> pq = new PriorityQueue<>();
        for (int i = 0; i < primes.length; i++) {
            pq.offer(new Node(i, 0, primes[i]));
        }
        int[] val = new int[n];
        val[0] = 1;
        for (int i = 1; i < n; ) {
            Node node = pq.poll();
            //skip duplicates (e.g 6 = 2*3 = 3*2)
            if (val[i - 1] != node.val) {
                val[i] = node.val;
                i++;
            }
            //node is out of the heap, so it is safe to update its key before re-inserting
            node.index = node.index + 1;
            node.val = primes[node.inputIndex] * val[node.index];
            pq.offer(node);
        }
        return val[n - 1];
    }

    int ugly(int n) {
        if (n <= 0) {
            throw new IllegalArgumentException("n must be positive: " + n);
        }
        int[] arr = new int[n];
        int count = 1;
        arr[0] = 1;
        int i2 = 0;
        int i3 = 0;
        int i5 = 0;
        while (count < n) {
            int minNumber = min(arr[i2] * 2, arr[i3] * 3, arr[i5] * 5);
            //advance every pointer that produced minNumber so duplicates are not added
            if (minNumber == arr[i2] * 2) {
                i2++;
            }
            if (minNumber == arr[i3] * 3) {
                i3++;
            }
            if (minNumber == arr[i5] * 5) {
                i5++;
            }
            arr[count++] = minNumber;
        }

        return arr[n - 1];
    }

    private int min(int a, int b, int c) {
        return Math.min(Math.min(a, b), c);
    }

    public static void main(String[] args) {
        UglyNumbers ugly = new UglyNumbers();
        System.out.println(ugly.ugly(150));
        int[] primes = {2, 3, 7, 11};
        System.out.println(ugly.nthSuperUglyNumber1(17, primes));
    }
}
