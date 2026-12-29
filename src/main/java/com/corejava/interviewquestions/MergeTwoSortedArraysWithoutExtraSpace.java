package com.corejava.interviewquestions;

import java.util.Arrays;

/*
Problem statement: Given two sorted arrays arr1[] and arr2[] of sizes n and m in non-decreasing order. Merge them in sorted order.
Modify arr1 so that it contains the first N elements and modify arr2 so that it contains the last M elements.

Example 1:
Input:  arr1[] = [1 4 8 10], arr2[] = [2 3 9]
Output: arr1[] = [1 2 3 4],  arr2[] = [8 9 10]

Example 2:
Input:  arr1[] = [1 3 5 7], arr2[] = [0 2 6 8 9]
Output: arr1[] = [0 1 2 3], arr2[] = [5 6 7 8 9]
 */

/**
 * Gap method (shell-sort style): treat both arrays as one virtual array of length n + m, compare elements
 * {@code gap} apart and swap if out of order, halving the gap (rounding up) until it reaches 1.
 * O((n + m) log(n + m)) time, O(1) extra space.
 */
public class MergeTwoSortedArraysWithoutExtraSpace {

    public static void merge(int[] arr1, int[] arr2) {
        int n = arr1.length;
        int total = n + arr2.length;
        if (total < 2) {
            return;
        }
        int gap = nextGap(total);
        while (true) {
            for (int left = 0, right = gap; right < total; left++, right++) {
                if (get(arr1, arr2, left) > get(arr1, arr2, right)) {
                    int tmp = get(arr1, arr2, left);
                    set(arr1, arr2, left, get(arr1, arr2, right));
                    set(arr1, arr2, right, tmp);
                }
            }
            if (gap == 1) {
                return;
            }
            gap = nextGap(gap);
        }
    }

    private static int nextGap(int gap) {
        return gap / 2 + gap % 2; // ceil(gap / 2)
    }

    private static int get(int[] arr1, int[] arr2, int index) {
        return index < arr1.length ? arr1[index] : arr2[index - arr1.length];
    }

    private static void set(int[] arr1, int[] arr2, int index, int value) {
        if (index < arr1.length) {
            arr1[index] = value;
        } else {
            arr2[index - arr1.length] = value;
        }
    }

    public static void main(String[] args) {
        int[] a1 = {1, 4, 8, 10}, a2 = {2, 3, 9};
        merge(a1, a2);
        System.out.println(Arrays.toString(a1) + " " + Arrays.toString(a2)); // [1, 2, 3, 4] [8, 9, 10]
        int[] b1 = {1, 3, 5, 7}, b2 = {0, 2, 6, 8, 9};
        merge(b1, b2);
        System.out.println(Arrays.toString(b1) + " " + Arrays.toString(b2)); // [0, 1, 2, 3] [5, 6, 7, 8, 9]
    }
}
