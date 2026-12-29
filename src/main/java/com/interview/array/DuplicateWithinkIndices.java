package com.interview.array;

import java.util.HashSet;
import java.util.Set;

/**
 * Determines whether an array contains two equal elements whose indices differ by at most k.
 *
 * Sliding window: keep the last k elements in a set.
 *
 * Time complexity O(n)
 * Space complexity O(k)
 */
public class DuplicateWithinkIndices {

    public boolean duplicate(int[] arr, int k) {
        if (k <= 0) {
            return false;
        }
        Set<Integer> window = new HashSet<>();
        for (int i = 0; i < arr.length; i++) {
            if (!window.add(arr[i])) {
                return true;
            }
            if (i >= k) {
                window.remove(arr[i - k]);
            }
        }
        return false;
    }

    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 11, 2, 5, 6};
        DuplicateWithinkIndices dk = new DuplicateWithinkIndices();
        System.out.println(dk.duplicate(arr, 3));
        System.out.println(dk.duplicate(arr, 2));
    }
}
