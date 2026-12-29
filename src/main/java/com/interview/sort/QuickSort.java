package com.interview.sort;

import java.util.Arrays;

/**
 * Recursive quick sort with a two-pointer (Hoare-like) partition around the first element.
 * Average O(n log n), worst O(n^2) time; O(log n) average recursion depth. Not stable.
 */
public class QuickSort {

    private void swap(int[] a, int i, int j) {
        int temp = a[i];
        a[i] = a[j];
        a[j] = temp;
    }

    /**
     * Partitions a[low..high] around pivot a[low]: afterwards a[low..j-1] <= pivot, a[j] == pivot and
     * a[j+1..high] > pivot. Returns j.
     */
    private int split1(int[] a, int low, int high) {
        int pivot = a[low];
        int i = low + 1;
        int j = high;
        while (i <= j) {
            if (a[i] <= pivot) {
                i++;
            } else if (a[j] > pivot) {
                j--;
            } else {
                swap(a, i++, j--);
            }
        }
        // a[j] <= pivot here (or j == low), so the pivot always belongs at j
        swap(a, low, j);
        return j;
    }

    public void sort(int[] a) {
        sort(a, 0, a.length - 1);
    }

    public void sort(int[] a, int low, int high) {
        if (low >= high) {
            return;
        }
        int pos = split1(a, low, high);
        sort(a, low, pos - 1);
        sort(a, pos + 1, high);
    }

    public static void main(String[] args) {
        QuickSort qs = new QuickSort();
        int[] a = {11, 19, 0, -1, 5, 6, 16, -3, 6, 0, 14, 18, 7, 21, 18, -6, -8};
        qs.sort(a, 0, a.length - 1);
        System.out.println(Arrays.toString(a));
        int[] dupPivot = {5, 3, 5};
        qs.sort(dupPivot);
        System.out.println(Arrays.toString(dupPivot)); // [3, 5, 5]
    }
}
