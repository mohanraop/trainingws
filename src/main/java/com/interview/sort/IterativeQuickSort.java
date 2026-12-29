package com.interview.sort;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * http://www.geeksforgeeks.org/iterative-quick-sort/
 * Quick sort with an explicit stack of (low, high) ranges instead of recursion.
 * Average O(n log n), worst O(n^2) time. Pushing the larger range first and the smaller one last means the
 * smaller range is processed first, keeping the stack at O(log n) ranges.
 * Test case
 * 0,1 or more elements in the array
 */
public class IterativeQuickSort {

    public void sort(int[] arr) {
        if (arr.length < 2) {
            return;
        }
        Deque<int[]> stack = new ArrayDeque<>();
        stack.push(new int[]{0, arr.length - 1});
        while (!stack.isEmpty()) {
            int[] range = stack.pop();
            int l = range[0];
            int h = range[1];
            int p = partition(arr, l, h);
            boolean leftNonTrivial = l < p - 1;
            boolean rightNonTrivial = p + 1 < h;
            if (p - l > h - p) {
                if (leftNonTrivial) stack.push(new int[]{l, p - 1});
                if (rightNonTrivial) stack.push(new int[]{p + 1, h});
            } else {
                if (rightNonTrivial) stack.push(new int[]{p + 1, h});
                if (leftNonTrivial) stack.push(new int[]{l, p - 1});
            }
        }
    }

    /** Lomuto-style partition around arr[low]; returns the pivot's final index. */
    private int partition(int[] arr, int low, int high) {
        int pivot = arr[low];
        int i = low + 1;
        for (int j = low + 1; j <= high; j++) {
            if (arr[j] < pivot) {
                swap(arr, i, j);
                i++;
            }
        }
        swap(arr, i - 1, low);
        return i - 1;
    }

    private void swap(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    public static void main(String[] args) {
        int[] arr = {3, 2, 8, 0, 11, -1, -5, 4, 32, -60, 44};
        IterativeQuickSort iqs = new IterativeQuickSort();
        iqs.sort(arr);
        System.out.println(Arrays.toString(arr));
        int[] empty = {};
        iqs.sort(empty);
        System.out.println(Arrays.toString(empty));
    }
}
