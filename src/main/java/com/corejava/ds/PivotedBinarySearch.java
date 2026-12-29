package com.corejava.ds;

/**
 * Search in a sorted array of distinct values that was rotated at an unknown pivot: find the pivot (index of the
 * maximum) with binary search, then binary search the correct sorted half. O(log n) time.
 */
public class PivotedBinarySearch {

    /** Returns the index of {@code key} in {@code array[low..high]}, or -1. */
    public int pivotedBinarySearch(int[] array, int key, int low, int high) {
        if (high < low) {
            return -1;
        }
        int pivot = findPivot(array, low, high);
        if (pivot == -1) {
            return binarySearch(array, key, low, high); // not rotated
        }
        if (array[pivot] == key) {
            return pivot;
        }
        if (array[low] <= key) {
            return binarySearch(array, key, low, pivot - 1);
        }
        return binarySearch(array, key, pivot + 1, high);
    }

    /** Index of the largest element (the one followed by the smallest), or -1 if the range is not rotated. */
    public int findPivot(int[] arr, int low, int high) {
        if (high < low) {
            return -1;
        }
        if (high == low) {
            return low;
        }
        int mid = low + (high - low) / 2;
        if (mid < high && arr[mid] > arr[mid + 1]) {
            return mid;
        }
        if (mid > low && arr[mid] < arr[mid - 1]) {
            return mid - 1;
        }
        if (arr[low] >= arr[mid]) {
            return findPivot(arr, low, mid - 1);
        }
        return findPivot(arr, mid + 1, high);
    }

    public int binarySearch(int[] array, int key, int low, int high) {
        while (low <= high) {
            int mid = low + (high - low) / 2;
            if (array[mid] == key) {
                return mid;
            }
            if (key > array[mid]) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        PivotedBinarySearch search = new PivotedBinarySearch();
        int[] rotated = {5, 6, 7, 8, 9, 10, 1, 2, 3};
        System.out.println("Index of 10 : " + search.pivotedBinarySearch(rotated, 10, 0, rotated.length - 1)); // 5
        System.out.println("Index of 2  : " + search.pivotedBinarySearch(rotated, 2, 0, rotated.length - 1));  // 7
        int[] sorted = {1, 2, 3, 4, 5};
        System.out.println("Index of 4 in unrotated array : " + search.pivotedBinarySearch(sorted, 4, 0, sorted.length - 1)); // 3
    }
}
