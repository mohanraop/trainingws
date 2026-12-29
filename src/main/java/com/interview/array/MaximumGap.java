package com.interview.array;

/**
 * Date 03/12/2016
 * @author mohan rao
 *
 * Given an unsorted array find maximum gap between consecutive element in sorted array.
 *
 * Bucket sort / pigeonhole: with n values in [min, max] the maximum gap is at least ceil((max - min) / (n - 1)).
 * Using n - 1 buckets of that width, the maximum gap can never be inside a bucket, so only each bucket's low and
 * high values are needed. Range computations use long so values near Integer.MIN_VALUE/MAX_VALUE do not overflow.
 *
 * Time complexity O(n)
 * Space complexity O(n)
 *
 * Reference
 * https://leetcode.com/problems/maximum-gap/
 */
public class MaximumGap {

    private static class Bucket {
        int low;
        int high;
        boolean isSet;
        void update(int val) {
            if (!isSet) {
                low = val;
                high = val;
                isSet = true;
            } else {
                low = Math.min(low, val);
                high = Math.max(high, val);
            }
        }
    }

    public int maximumGap(int[] input) {
        if (input == null || input.length < 2) {
            return 0;
        }
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;

        for (int value : input) {
            min = Math.min(min, value);
            max = Math.max(max, value);
        }
        if (min == max) {
            return 0;
        }

        long range = (long) max - min;
        long gap = (range + input.length - 2) / (input.length - 1);

        Bucket[] buckets = new Bucket[input.length - 1];

        for (int i = 0; i < buckets.length; i++) {
            buckets[i] = new Bucket();
        }

        for (int value : input) {
            if (value == max || value == min) {
                continue;
            }
            buckets[(int) (((long) value - min) / gap)].update(value);
        }

        long prev = min;
        long maxGap = 0;
        for (Bucket bucket : buckets) {
            if (!bucket.isSet) {
                continue;
            }
            maxGap = Math.max(maxGap, bucket.low - prev);
            prev = bucket.high;
        }

        return (int) Math.max(maxGap, max - prev);
    }

    public static void main(String[] args) {
        int[] input = {4, 3, 13, 2, 9, 7};
        MaximumGap mg = new MaximumGap();
        System.out.println(mg.maximumGap(input));
    }
}
