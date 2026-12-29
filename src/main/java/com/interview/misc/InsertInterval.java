package com.interview.misc;

import java.util.ArrayList;
import java.util.List;

/**
 * Date 03/21/2016
 * @author mohan rao
 *
 * Insert an interval into a list of sorted, non-overlapping intervals and merge where needed. Intervals ending
 * before the new one are copied, overlapping ones are merged into a copy of the new interval, and the rest are
 * copied after it. The input intervals are not modified.
 *
 * Time complexity O(n)
 *
 * https://leetcode.com/problems/insert-interval/
 */
public class InsertInterval {

    public static class Interval {
        int start;
        int end;

        @Override
        public String toString() {
            return "Interval{" +
                    "start=" + start +
                    ", end=" + end +
                    '}';
        }

        Interval(int s, int e) { start = s; end = e; }
    }

    public List<Interval> insert(List<Interval> intervals, Interval newInterval) {
        List<Interval> result = new ArrayList<>();
        Interval merged = new Interval(newInterval.start, newInterval.end);
        boolean alreadyAdded = false;
        for (Interval interval : intervals) {
            if (interval.end < merged.start) {
                result.add(interval);
            } else if (interval.start > merged.end) {
                if (!alreadyAdded) {
                    result.add(merged);
                    alreadyAdded = true;
                }
                result.add(interval);
            } else {
                // overlapping: grow the merged interval (it is already in the result if it was added)
                merged.start = Math.min(merged.start, interval.start);
                merged.end = Math.max(merged.end, interval.end);
                if (!alreadyAdded) {
                    result.add(merged);
                    alreadyAdded = true;
                }
            }
        }
        if (!alreadyAdded) {
            result.add(merged);
        }
        return result;
    }

    public static void main(String[] args) {
        List<Interval> input = List.of(new Interval(1, 3), new Interval(6, 7), new Interval(9, 10), new Interval(11, 12));
        InsertInterval ii = new InsertInterval();
        System.out.println(ii.insert(input, new Interval(13, 15)));
        System.out.println(ii.insert(input, new Interval(2, 9)));
    }
}
