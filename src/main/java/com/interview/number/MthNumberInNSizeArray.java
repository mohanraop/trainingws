package com.interview.number;

import java.util.Arrays;

/**
 * @author mohan rao
 * Date 01/21/2016
 *
 * Given a number n, find the mth (1-based) permutation of [1..n] in lexicographical order.
 * <p>
 * There are (n-1)! permutations starting with each value, so the first element is the
 * ((m-1) / (n-1)! + 1)th unused value; recurse on the remaining positions with m reduced accordingly.
 * <p>
 * Time complexity O(n^2), space complexity O(n). n! must fit in an int (n <= 12).
 */
public class MthNumberInNSizeArray {

    public int[] find(int n, int m) {
        if (m < 1 || m > factorial(n)) {
            throw new IllegalArgumentException("m must be between 1 and n!");
        }
        boolean[] used = new boolean[n];
        int[] result = new int[n];
        find(result, used, 0, n, m);
        return result;
    }

    private void find(int[] result, boolean[] used, int start, int n, int m) {
        if (start == n) {
            return;
        }
        int blockSize = factorial(n - start - 1);
        int index = (m - 1) / blockSize + 1;
        int i = nthUnused(used, index);
        used[i] = true;
        result[start] = i + 1;
        find(result, used, start + 1, n, m - (index - 1) * blockSize);
    }

    private int nthUnused(boolean[] used, int n) {
        int unused = 0;
        for (int i = 0; i < used.length; i++) {
            if (!used[i] && ++unused == n) {
                return i;
            }
        }
        throw new IllegalArgumentException();
    }

    private int factorial(int n) {
        int result = 1;
        for (int i = 2; i <= n; i++) {
            result = Math.multiplyExact(result, i);
        }
        return result;
    }

    public static void main(String[] args) {
        MthNumberInNSizeArray mn = new MthNumberInNSizeArray();
        int n = 5;
        int m = 120;
        for (int i = 1; i <= m; i++) {
            System.out.println(Arrays.toString(mn.find(n, i)));
        }
    }
}
