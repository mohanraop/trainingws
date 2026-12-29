package com.interview.stackqueue;

import java.util.Collections;
import java.util.PriorityQueue;

/**
 * Date 03/03/2016
 * @author mohan rao
 *
 * Find median in stream of numbers.
 * maxPq (a max-heap) holds the smaller half and minPq (a min-heap) the larger half; maxPq has the same
 * size as minPq or one more. addNum is O(log n), findMedian O(1).
 *
 * https://leetcode.com/problems/find-median-from-data-stream/
 */
public class MedianFinder {

    private final PriorityQueue<Integer> minPq = new PriorityQueue<>();
    private final PriorityQueue<Integer> maxPq = new PriorityQueue<>(Collections.reverseOrder());

    // Adds a number into the data structure.
    public void addNum(int num) {
        if (maxPq.isEmpty()) {
            maxPq.offer(num);
            return;
        }
        if (maxPq.size() == minPq.size()) {
            if (minPq.peek() < num) {
                maxPq.offer(minPq.poll());
                minPq.offer(num);
            } else {
                maxPq.offer(num);
            }
        } else {
            if (num >= maxPq.peek()) {
                minPq.offer(num);
            } else {
                minPq.offer(maxPq.poll());
                maxPq.offer(num);
            }
        }
    }

    // Returns the median of current data stream
    public double findMedian() {
        if (maxPq.isEmpty()) {
            throw new IllegalStateException("No numbers added yet");
        }
        if (minPq.size() == maxPq.size()) {
            return ((double) minPq.peek() + maxPq.peek()) / 2;
        }
        return maxPq.peek();
    }

    public static void main(String[] args) {
        MedianFinder mf = new MedianFinder();
        for (int num : new int[]{4, 8, 2, 11, 13, 14, -1}) {
            mf.addNum(num);
            System.out.println(mf.findMedian());
        }
    }
}
