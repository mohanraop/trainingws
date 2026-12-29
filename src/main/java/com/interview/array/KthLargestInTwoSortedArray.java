package com.interview.array;

/**
 * Find the k-th smallest element in the union of two sorted arrays in sub-linear time
 * (despite the historical method names, these return the k-th <em>smallest</em> element).
 *
 * {@link #kthLargest(int[], int[], int)} - 1-based k. Repeatedly compares the middles of the remaining ranges
 * and discards a half that cannot contain the answer. Time O(log m * log n) worst case, space O(log(m + n)) stack.
 * {@link #kthLargest1} - 0-based k. Splits k proportionally between the two arrays and discards the smaller
 * prefix. Time O(log(m + n)) on average, space O(log(m + n)) stack.
 *
 * http://stackoverflow.com/questions/4686823/given-2-sorted-arrays-of-integers-find-the-nth-largest-number-in-sublinear-time
 * http://articles.leetcode.com/2011/01/find-k-th-smallest-element-in-union-of.html
 */
public class KthLargestInTwoSortedArray {

    /**
     * Returns the k-th (0-based) smallest element of arr1[low1..high1] and arr2[low2..high2].
     */
    public int kthLargest1(int[] arr1, int[] arr2, int low1, int high1, int low2, int high2, int k) {
        int len1 = high1 - low1 + 1;
        int len2 = high2 - low2 + 1;

        if (len1 == 0) {
            return arr2[low2 + k];
        }
        if (len2 == 0) {
            return arr1[low1 + k];
        }
        if (k == 0) {
            return Math.min(arr1[low1], arr2[low2]);
        }

        //mid1 + mid2 = k - 1 relative to the lows, so arr1[low1..mid1] and arr2[low2..mid2] hold k + 1 elements.
        int mid1 = (int) ((long) len1 * k / (len1 + len2));
        int mid2 = k - mid1 - 1;

        mid1 = low1 + mid1;
        mid2 = low2 + mid2;

        if (arr1[mid1] > arr2[mid2]) {
            //arr2[low2..mid2] are all smaller than the answer, and nothing after arr1[mid1] can be the answer.
            k = k - (mid2 - low2) - 1;
            high1 = mid1;
            low2 = mid2 + 1;
        } else {
            k = k - (mid1 - low1) - 1;
            high2 = mid2;
            low1 = mid1 + 1;
        }
        return kthLargest1(arr1, arr2, low1, high1, low2, high2, k);
    }

    /**
     * Returns the k-th (1-based) smallest element of the union of the two sorted arrays.
     */
    public int kthLargest(int[] input1, int[] input2, int k) {
        if (k < 1 || k > input1.length + input2.length) {
            throw new IllegalArgumentException("k must be in [1, " + (input1.length + input2.length) + "]");
        }
        return kthLargest(input1, input2, 0, input1.length - 1, 0, input2.length - 1, k);
    }

    private int kthLargest(int[] input1, int[] input2, int l1, int h1, int l2, int h2, int k) {
        if (l1 > h1) {
            return input2[l2 + k - 1];
        }
        if (l2 > h2) {
            return input1[l1 + k - 1];
        }

        if ((h1 - l1 + 1) + (h2 - l2 + 1) == k) {
            return Math.max(input1[h1], input2[h2]);
        }

        if (k == 1) {
            return Math.min(input1[l1], input2[l2]);
        }

        //handle the situation where only one element is left in either of the arrays.
        //e.g k = 2, arr1 = 8 and arr2 = 1,9,11
        //8 is either before 1, between 1 and 9, or after 9. In all these cases the answer is 1, 8 or 9.
        if (l2 == h2) {
            return kthWithSingleElement(input1, l1, input2[l2], k);
        }
        if (l1 == h1) {
            return kthWithSingleElement(input2, l2, input1[l1], k);
        }

        int m1 = (h1 + l1) >>> 1;
        int m2 = (h2 + l2) >>> 1;

        int diff1 = m1 - l1 + 1;
        int diff2 = m2 - l2 + 1;
        if (diff1 + diff2 >= k) {
            if (input1[m1] < input2[m2]) {
                return kthLargest(input1, input2, l1, h1, l2, m2, k);
            } else {
                return kthLargest(input1, input2, l1, m1, l2, h2, k);
            }
        } else {
            if (input1[m1] < input2[m2]) {
                return kthLargest(input1, input2, m1 + 1, h1, l2, h2, k - diff1);
            } else {
                return kthLargest(input1, input2, l1, h1, m2 + 1, h2, k - diff2);
            }
        }
    }

    /**
     * k-th (1-based, 2 &lt;= k &lt;= remaining length of arr) smallest of arr[low..] plus one extra element.
     */
    private int kthWithSingleElement(int[] arr, int low, int single, int k) {
        if (arr[low + k - 1] < single) {
            return arr[low + k - 1];
        } else if (arr[low + k - 2] > single) {
            return arr[low + k - 2];
        } else {
            return single;
        }
    }

    public static void main(String[] args) {
        KthLargestInTwoSortedArray kis = new KthLargestInTwoSortedArray();
        int[] input1 = {1, 4, 7, 11, 17, 21};
        int[] input2 = {-4, -1, 3, 4, 6, 28, 35, 41, 56, 70};
        int total = input1.length + input2.length;
        for (int i = 0; i < total; i++) {
            System.out.print(kis.kthLargest(input1, input2, i + 1) + " ");
        }
        System.out.println();
        for (int i = 0; i < total; i++) {
            System.out.print(kis.kthLargest1(input1, input2, 0, input1.length - 1, 0, input2.length - 1, i) + " ");
        }
        System.out.println();
    }
}
