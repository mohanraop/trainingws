package com.interview.dynamic;

/**
 * Count binary strings of length n without consecutive 1s.
 * <p>
 * a[i] = number of valid strings of length i+1 ending in 0, b[i] = ending in 1.
 * a[i] = a[i-1] + b[i-1] (a 0 can follow anything), b[i] = a[i-1] (a 1 can only follow a 0).
 * It is really a straight up fibonacci series with values 1,2,3,5,8,13....
 * <p>
 * Time O(n). Space O(n) for {@link #count(int)} and O(1) for {@link #countSimple(int)}.
 * <p>
 * http://www.geeksforgeeks.org/count-number-binary-strings-without-consecutive-1s/
 */
public class CountNumberOfBinaryWithoutConsecutive1s {

    public int count(int n) {
        if (n <= 0) {
            return n == 0 ? 1 : 0; //only the empty string has length 0
        }
        int[] a = new int[n];
        int[] b = new int[n];

        a[0] = 1;
        b[0] = 1;

        for (int i = 1; i < n; i++) {
            a[i] = a[i - 1] + b[i - 1];
            b[i] = a[i - 1];
        }

        return a[n - 1] + b[n - 1];
    }

    public int countSimple(int n) {
        if (n <= 0) {
            return n == 0 ? 1 : 0;
        }
        int endsWith0 = 1;
        int endsWith1 = 1;

        for (int i = 1; i < n; i++) {
            int tmp = endsWith0;
            endsWith0 = endsWith0 + endsWith1;
            endsWith1 = tmp;
        }

        return endsWith0 + endsWith1;
    }

    public static void main(String[] args) {
        CountNumberOfBinaryWithoutConsecutive1s cnb = new CountNumberOfBinaryWithoutConsecutive1s();
        System.out.println(cnb.count(5));
        System.out.println(cnb.countSimple(5));
    }
}
