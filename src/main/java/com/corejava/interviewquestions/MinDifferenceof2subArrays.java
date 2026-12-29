package com.corejava.interviewquestions;

/**
 * Partition non-negative integers into two subsets with the minimum difference of sums.
 * Subset-sum DP: reachable[s] says whether some subset sums to s; the best split uses the largest reachable
 * s <= sum/2. O(n * sum) time, O(sum) space.
 */
class MinDifferenceof2subArrays {

    static int minDifference(int[] arr, int n) {
        int sum = 0;
        for (int i = 0; i < n; i++) {
            if (arr[i] < 0) {
                throw new IllegalArgumentException("values must be non-negative");
            }
            sum += arr[i];
        }
        int half = sum / 2;
        boolean[] reachable = new boolean[half + 1];
        reachable[0] = true;
        for (int i = 0; i < n; i++) {
            // iterate downwards so each element is used at most once
            for (int s = half; s >= arr[i]; s--) {
                if (reachable[s - arr[i]]) {
                    reachable[s] = true;
                }
            }
        }
        for (int s = half; s >= 0; s--) {
            if (reachable[s]) {
                return sum - 2 * s; // the other subset sums to sum - s
            }
        }
        return sum; // unreachable: reachable[0] is always true
    }

    public static void main(String[] args) {
        int[] arr = {1, 6, 11, 5};
        System.out.println("The Minimum difference of 2 sets is " + minDifference(arr, arr.length)); // 1
        int[] arr2 = {2, 4};
        System.out.println("The Minimum difference of 2 sets is " + minDifference(arr2, arr2.length)); // 2
    }
}
