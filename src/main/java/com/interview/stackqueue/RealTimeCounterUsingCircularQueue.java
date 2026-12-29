package com.interview.stackqueue;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Approximate count of events in the last MAX_BOUND ms using fixed size buckets of BOUND ms instead of one
 * queue entry per event. Memory is O(MAX_BOUND / BOUND) buckets no matter how many events arrive; the
 * price is that whole buckets expire at once, so the count is accurate to within one bucket.
 * Times passed in must be non decreasing.
 */
public class RealTimeCounterUsingCircularQueue {

    private static final class Node {
        private final long time;
        private int count;

        Node(long time) {
            this.time = time;
        }
    }

    private static final int BOUND = 100;
    private static final int MAX_BOUND = 1000;

    private int count = 0;
    private final Deque<Node> queue = new ArrayDeque<>();

    public void add(long time) {
        evictExpired(time);
        long bucketStart = time / BOUND * BOUND;
        Node last = queue.peekLast();
        if (last == null || last.time != bucketStart) {
            last = new Node(bucketStart);
            queue.offerLast(last);
        }
        last.count++;
        count++;
    }

    public int getCount(long time) {
        evictExpired(time);
        return count;
    }

    private void evictExpired(long time) {
        while (!queue.isEmpty() && time - queue.peekFirst().time > MAX_BOUND) {
            // the evicted bucket's events must leave the running total too
            count -= queue.pollFirst().count;
        }
    }

    public static void main(String[] args) {
        RealTimeCounterUsingCircularQueue src = new RealTimeCounterUsingCircularQueue();
        for (long t : new long[]{10, 70, 80, 120, 150, 450, 750, 799, 1001, 1010, 1210}) {
            src.add(t);
        }
        System.out.println(src.getCount(1515));
        src.add(5000);
        System.out.println(src.getCount(5000)); // 1: everything older has expired
    }
}
