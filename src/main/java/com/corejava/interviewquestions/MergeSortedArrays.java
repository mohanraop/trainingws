package com.corejava.interviewquestions;

import java.util.Arrays;

/** Three-way merge of sorted arrays into one sorted array without duplicates. O(a + b + c) time. */
public class MergeSortedArrays {

    public static void main(String[] args) {
        int[] a = {1, 3, 5, 7, 7, 9};
        int[] b = {2, 4, 6, 7};
        int[] c = {11};
        System.out.println(Arrays.toString(mergeDistinct(a, b, c)));               // [1, 2, 3, 4, 5, 6, 7, 9, 11]
        System.out.println(Arrays.toString(mergeDistinct(new int[]{-2, 0}, new int[]{0}, new int[]{}))); // [-2, 0]
    }

    static int[] mergeDistinct(int[] a, int[] b, int[] c) {
        int[] result = new int[a.length + b.length + c.length];
        int i = 0, j = 0, k = 0, size = 0;
        while (i < a.length || j < b.length || k < c.length) {
            // exhausted arrays are treated as +infinity; long avoids clashing with a real Integer.MAX_VALUE
            long m = i < a.length ? a[i] : Long.MAX_VALUE;
            long n = j < b.length ? b[j] : Long.MAX_VALUE;
            long o = k < c.length ? c[k] : Long.MAX_VALUE;
            int val = (int) Math.min(m, Math.min(n, o));
            if (size == 0 || result[size - 1] != val) {
                result[size++] = val;
            }
            if (val == m) {
                i++;
            }
            if (val == n) {
                j++;
            }
            if (val == o) {
                k++;
            }
        }
        return Arrays.copyOf(result, size);
    }
}
