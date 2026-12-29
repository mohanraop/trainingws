package com.interview.array;

/**
 * Find the length of the shortest subarray which, when sorted, makes the whole array sorted.
 *
 * Find the first dip from the left and the first dip from the right, take the min and max of the part between
 * them, then extend the part to the left while elements are greater than that min and to the right while elements
 * are smaller than that max.
 *
 * Time complexity O(n)
 * Space complexity O(1)
 *
 * http://www.geeksforgeeks.org/minimum-length-unsorted-subarray-sorting-which-makes-the-complete-array-sorted/
 */
public class MinimumSortedWhichSortsEntireArray {

    public int minLength(int[] arr) {
        int i = 0;
        while (i < arr.length - 1 && arr[i] <= arr[i + 1]) {
            i++;
        }
        if (i >= arr.length - 1) {
            return 0;
        }
        int j = arr.length - 1;
        while (j > 0 && arr[j] >= arr[j - 1]) {
            j--;
        }

        int max = Integer.MIN_VALUE;
        int min = Integer.MAX_VALUE;
        for (int k = i; k <= j; k++) {
            max = Math.max(max, arr[k]);
            min = Math.min(min, arr[k]);
        }
        //x and y end up just outside the subarray that has to be sorted.
        int x = i - 1;
        while (x >= 0 && arr[x] > min) {
            x--;
        }
        int y = j + 1;
        while (y < arr.length && arr[y] < max) {
            y++;
        }
        return y - x - 1;
    }

    public static void main(String[] args) {
        MinimumSortedWhichSortsEntireArray msw = new MinimumSortedWhichSortsEntireArray();
        System.out.println(msw.minLength(new int[]{4, 5, 10, 21, 18, 23, 7, 8, 19, 34, 38}));
        System.out.println(msw.minLength(new int[]{4, 5, 6, 12, 11, 15}));
        System.out.println(msw.minLength(new int[]{4, 5, 6, 10, 11, 15}));
        System.out.println(msw.minLength(new int[]{1, 2, 2, 3}));
    }
}
