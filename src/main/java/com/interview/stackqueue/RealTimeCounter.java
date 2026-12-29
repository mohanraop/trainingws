package com.interview.stackqueue;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Count calls in the last second (1000 ms). Timestamps are kept in a FIFO queue; old ones are evicted from
 * the front on every call. Amortized O(1) per call, O(calls in the window) space.
 * Timestamps passed in must be non decreasing.
 */
public class RealTimeCounter {

    private static final long WINDOW_MILLIS = 1000;
    private final Deque<Long> secQueue = new ArrayDeque<>();

    public void add(long currentTimeInMills) {
        evictOlderThanWindow(currentTimeInMills);
        secQueue.offerLast(currentTimeInMills);
    }

    public long getCallsInLastSec(long currentTimeInMills) {
        evictOlderThanWindow(currentTimeInMills);
        return secQueue.size();
    }

    private void evictOlderThanWindow(long currentTimeInMills) {
        while (!secQueue.isEmpty() && currentTimeInMills - WINDOW_MILLIS > secQueue.peekFirst()) {
            secQueue.pollFirst();
        }
    }

    public static void main(String[] args) {
        RealTimeCounter rtc = new RealTimeCounter();
        rtc.add(100);
        rtc.add(300);
        rtc.add(550);
        System.out.println(rtc.getCallsInLastSec(780));
        System.out.println(rtc.getCallsInLastSec(1280));
        rtc.add(1540);
        System.out.println(rtc.getCallsInLastSec(1551));
        rtc.add(1570);
        System.out.println(rtc.getCallsInLastSec(2651));
    }
}
