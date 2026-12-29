package com.interview.array;

/**
 * Find the gas station from which a truck can complete a full circular tour, or -1 if none exists.
 *
 * {@link #startTour} - single greedy pass: whenever the running gas becomes negative, no station between the current
 * start and here can be a valid start, so restart from the next station. Time O(n), space O(1).
 * {@link #startTour1} - the best start is the start of the maximum circular subarray of (gas - required),
 * found with {@link KadaneWrapArray}; the candidate is then verified with an actual trip. Time O(n), space O(n).
 *
 * http://www.geeksforgeeks.org/find-a-tour-that-visits-all-stations/
 * Test cases
 * Check if length of both input array is same
 * Check that there exists a path after kadane wrap responds
 * Check that there is at least one positive difference before you call kadane
 */
public class GasStationCircle {

    public int startTour(int[] gasAvailable, int[] gasRequired) {
        validate(gasAvailable, gasRequired);
        if (gasAvailable.length == 0) {
            return -1;
        }
        int start = -1;
        int end = 0;
        int currentGas = 0;
        boolean visitedOnce = false;
        while (start != end) {
            currentGas += gasAvailable[end] - gasRequired[end];
            if (start == -1) {
                start = end;
            }
            if (end == gasAvailable.length - 1) {
                //passing the last station a second time means every start has been tried.
                if (visitedOnce) {
                    return -1;
                }
                visitedOnce = true;
            }
            if (currentGas < 0) {
                start = -1;
                currentGas = 0;
            }
            end = (end + 1) % gasAvailable.length;
        }
        return end;
    }

    /**
     * If it is not guaranteed that tour exists then once you get
     * result of kadanewrap make an actual trip to see if value is positive
     * @return -1 if no solution exists otherwise returns gas station at which to start.
     */
    public int startTour1(int[] gasAvailable, int[] gasRequired) {
        validate(gasAvailable, gasRequired);
        int[] diff = new int[gasAvailable.length];
        boolean allNegative = true;
        for (int i = 0; i < diff.length; i++) {
            diff[i] = gasAvailable[i] - gasRequired[i];
            if (diff[i] >= 0) {
                allNegative = false;
            }
        }
        if (allNegative) {
            return -1;
        }

        Triplet t = new KadaneWrapArray().kadaneWrap(diff);
        //make sure this solution leads to answer
        int i = t.start();
        int netGas = 0;
        do {
            netGas += diff[i];
            i = (i + 1) % diff.length;
            if (netGas < 0) {
                return -1;
            }
        } while (i != t.start());

        return t.start();
    }

    private void validate(int[] gasAvailable, int[] gasRequired) {
        if (gasAvailable.length != gasRequired.length) {
            throw new IllegalArgumentException("gasAvailable and gasRequired must have the same length");
        }
    }

    public static void main(String[] args) {
        GasStationCircle gsc = new GasStationCircle();
        int[] gasAvailable = {4, 4, 6};
        int[] gasRequired = {5, 6, 1};
        System.out.println(gsc.startTour(gasAvailable, gasRequired));
        System.out.println(gsc.startTour1(gasAvailable, gasRequired));
    }
}
