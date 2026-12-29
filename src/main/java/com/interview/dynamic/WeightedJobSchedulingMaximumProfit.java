package com.interview.dynamic;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Immutable job with a [start, end) interval and a profit.
 */
record Job(int start, int end, int profit) {
}

/**
 * Orders jobs by finish time.
 */
class FinishTimeComparator implements Comparator<Job> {

    @Override
    public int compare(Job arg0, Job arg1) {
        return Integer.compare(arg0.end(), arg1.end());
    }
}

/**
 * http://www.cs.princeton.edu/courses/archive/spr05/cos423/lectures/06dynamic-programming.pdf
 * Given set of jobs with start and end interval and profit, how to maximize profit such that
 * jobs in subset do not overlap.
 *
 * T[i] is the best profit using jobs 0..i (sorted by finish time). T is non decreasing, so the
 * best compatible predecessor is the last job finishing at or before jobs[i].start, found by binary search.
 * Time O(n log n), space O(n).
 */
public class WeightedJobSchedulingMaximumProfit {

    /**
     * Sort the jobs by finish time.
     * For every job find the last job which does not overlap with this job
     * and see if this job profit plus profit till that non overlapping job is greater
     * than profit till previous job.
     * @param input jobs to schedule (not modified)
     * @return maximum profit of a set of non overlapping jobs
     */
    public int maximum(Job[] input) {
        if (input.length == 0) {
            return 0;
        }
        Job[] jobs = input.clone();
        Arrays.sort(jobs, new FinishTimeComparator());

        int[] T = new int[jobs.length];
        T[0] = jobs[0].profit();
        for (int i = 1; i < jobs.length; i++) {
            T[i] = Math.max(jobs[i].profit(), T[i - 1]);
            int j = lastNonOverlapping(jobs, i);
            if (j >= 0) {
                T[i] = Math.max(T[i], jobs[i].profit() + T[j]);
            }
        }
        return T[jobs.length - 1];
    }

    /**
     * Index of the last job among jobs[0..i) with end <= jobs[i].start, or -1 if there is none.
     */
    private int lastNonOverlapping(Job[] jobs, int i) {
        int lo = 0;
        int hi = i - 1;
        int found = -1;
        while (lo <= hi) {
            int mid = lo + (hi - lo) / 2;
            if (jobs[mid].end() <= jobs[i].start()) {
                found = mid;
                lo = mid + 1;
            } else {
                hi = mid - 1;
            }
        }
        return found;
    }

    public static void main(String[] args) {
        Job[] jobs = {
                new Job(1, 3, 5),
                new Job(2, 5, 6),
                new Job(4, 6, 5),
                new Job(6, 7, 4),
                new Job(5, 8, 11),
                new Job(7, 9, 2)
        };
        WeightedJobSchedulingMaximumProfit mp = new WeightedJobSchedulingMaximumProfit();
        System.out.println(mp.maximum(jobs));
    }
}
