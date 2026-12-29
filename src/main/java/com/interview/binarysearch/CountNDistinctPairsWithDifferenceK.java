package com.interview.binarysearch;

import java.util.Arrays;

/**
 * Count distinct pairs (a, b) in the array with b - a = k.
 * Sort, then for every distinct value a binary search a + k to its right. O(n log n).
 * Note: sorts the given array in place.
 * http://www.geeksforgeeks.org/count-pairs-difference-equal-k/
 */
public class CountNDistinctPairsWithDifferenceK {

    public int count(int[] arr, int k) {
        k = Math.abs(k);
        Arrays.sort(arr);
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            // skip duplicates so each distinct pair is counted once
            if (i > 0 && arr[i] == arr[i - 1]) {
                continue;
            }
            if (binarySearch(arr, i + 1, arr.length - 1, (long) arr[i] + k)) {
                count++;
            }
        }
        return count;
    }

    private boolean binarySearch(int[] arr, int start, int end, long num) {
        while (start <= end) {
            int mid = (start + end) >>> 1;
            if (arr[mid] == num) {
                return true;
            } else if (arr[mid] > num) {
                end = mid - 1;
            } else {
                start = mid + 1;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        CountNDistinctPairsWithDifferenceK cn = new CountNDistinctPairsWithDifferenceK();
        System.out.println(cn.count(new int[]{1, 2, 3, 4, 5, 7, 9}, 3)); // (1,4) (2,5) (4,7) -> 3
        System.out.println(cn.count(new int[]{1, 1, 4, 4}, 3));          // (1,4) -> 1
    }
}
