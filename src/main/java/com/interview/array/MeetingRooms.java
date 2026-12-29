package com.interview.array;

import java.util.Arrays;
import java.util.PriorityQueue;

/**
 * Date 05/01/2016
 * @author mohan rao
 *
 * Given an array of meeting time intervals consisting of start and end times [[s1,e1],[s2,e2],...] (si < ei),
 * find the minimum number of conference rooms required.
 *
 * minMeetingRooms1 - sort start and end times separately; a meeting starting before the earliest unfinished
 * meeting ends needs a new room.
 * minMeetingRooms - sort by start time and keep a min-heap of rooms ordered by end time.
 *
 * Both methods have time complexity of O(n log n) and space complexity of O(n).
 * Note: minMeetingRooms sorts the given array in place.
 *
 * https://leetcode.com/problems/meeting-rooms-ii/
 */
public class MeetingRooms {

    public static class Interval {
        final int start;
        final int end;

        Interval() {
            this(0, 0);
        }

        Interval(int start, int end) {
            this.start = start;
            this.end = end;
        }
    }

    public int minMeetingRooms1(Interval[] intervals) {
        int[] start = new int[intervals.length];
        int[] end = new int[intervals.length];

        for (int i = 0; i < intervals.length; i++) {
            start[i] = intervals[i].start;
            end[i] = intervals[i].end;
        }

        Arrays.sort(start);
        Arrays.sort(end);

        int j = 0;
        int rooms = 0;
        for (int i = 0; i < start.length; i++) {
            if (start[i] < end[j]) {
                rooms++;
            } else {
                j++;
            }
        }
        return rooms;
    }

    public int minMeetingRooms(Interval[] intervals) {
        if (intervals.length == 0) {
            return 0;
        }
        Arrays.sort(intervals, (a, b) -> Integer.compare(a.start, b.start));
        PriorityQueue<Interval> pq = new PriorityQueue<>((a, b) -> Integer.compare(a.end, b.end));
        pq.offer(intervals[0]);
        int rooms = 1;
        for (int i = 1; i < intervals.length; i++) {
            Interval it = pq.poll();
            if (it.end <= intervals[i].start) {
                it = new Interval(it.start, intervals[i].end);
            } else {
                rooms++;
                pq.offer(intervals[i]);
            }
            pq.offer(it);
        }
        return rooms;
    }

    public static void main(String[] args) {
        MeetingRooms meetingRooms = new MeetingRooms();
        Interval[] intervals = {new Interval(0, 30), new Interval(5, 10), new Interval(15, 20)};
        System.out.println(meetingRooms.minMeetingRooms1(intervals));
        System.out.println(meetingRooms.minMeetingRooms(intervals));
    }
}
