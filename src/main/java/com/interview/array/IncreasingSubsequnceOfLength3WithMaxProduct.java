package com.interview.array;

import java.util.TreeSet;

/**
 * Find the maximum product of an increasing subsequence of length three (a[i] &lt; a[j] &lt; a[k], i &lt; j &lt; k).
 *
 * For every middle element a[j] find
 * - LGN[j]: the largest element on its left that is smaller than a[j] (a balanced BST / {@link TreeSet#lower}
 *   gives this in O(log n)), and
 * - RGN[j]: the largest element on its right, if it is greater than a[j] (a running maximum from the right).
 * Every middle element with both neighbours forms a candidate triplet.
 *
 * Note: maximising each neighbour independently is only optimal when the product grows with them, i.e. for
 * positive numbers, which is the setting of the original problem.
 *
 * Time complexity O(n log n)
 * Space complexity O(n)
 *
 * http://www.geeksforgeeks.org/increasing-subsequence-of-length-three-with-maximum-product/
 * Test cases
 * Negative numbers
 * 0 in the input
 * No increasing triplet
 */
public class IncreasingSubsequnceOfLength3WithMaxProduct {

    /**
     * @return the maximum product, or {@link Long#MIN_VALUE} if there is no increasing triplet.
     */
    public long maxProduct(int[] arr) {
        int n = arr.length;
        if (n < 3) {
            return Long.MIN_VALUE;
        }
        //null means "no such element", so 0 and negative values are handled correctly.
        Integer[] rgn = new Integer[n];
        int max = arr[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            if (max > arr[i]) {
                rgn[i] = max;
            }
            max = Math.max(max, arr[i]);
        }

        Integer[] lgn = new Integer[n];
        TreeSet<Integer> seen = new TreeSet<>();
        seen.add(arr[0]);
        for (int i = 1; i < n; i++) {
            lgn[i] = seen.lower(arr[i]);
            seen.add(arr[i]);
        }

        long maxProduct = Long.MIN_VALUE;
        for (int i = 1; i < n - 1; i++) {
            if (lgn[i] != null && rgn[i] != null) {
                maxProduct = Math.max(maxProduct, (long) lgn[i] * arr[i] * rgn[i]);
            }
        }
        return maxProduct;
    }

    public static void main(String[] args) {
        IncreasingSubsequnceOfLength3WithMaxProduct iss = new IncreasingSubsequnceOfLength3WithMaxProduct();
        System.out.println(iss.maxProduct(new int[]{6, 7, 8, 1, 2, 3, 9, 10}));
        System.out.println(iss.maxProduct(new int[]{1, 5, 10, 8, 9}));
        System.out.println(iss.maxProduct(new int[]{0, 1, 2}));
    }
}
