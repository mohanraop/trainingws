package com.interview.dynamic;

/**
 * Date 03/28/2015
 * @author tusrao
 *
 * Fibonacci series
 * Given a number find the fibonacci series value for that number (f(0) = 0, f(1) = 1)
 * e.g n = 3 -> 2
 *     n = 4 -> 3
 *     n = 5 -> 5
 *
 * Solution
 * Recursively it can calculated very easily by f(n) = f(n-1) + f(n-2)
 * For Dp version we do not recalculate f(n-1) and f(n-2) but keep it in a and b
 * DP: time O(n), space O(1). Recursive: time O(2^n).
 * Note the int result overflows for n > 46.
 *
 * Test cases
 * 1) Negative number
 * 2) 0
 * 3) 1
 * 4) Very high number
 */
public class FibonacciSeries {

    /**
     * DP version where we do not recalculate values but just keep last 2
     * calculate values
     */
    public int fibonacciSeries(int n) {
        requireNonNegative(n);
        if (n <= 1) {
            return n;
        }
        int n1 = 0;
        int n2 = 1;
        for (int i = 2; i <= n; i++) {
            int sum = n1 + n2;
            n1 = n2;
            n2 = sum;
        }
        return n2;
    }

    /**
     * Recursive and slow version. Recalculates same value over and over again.
     * Becomes impractically slow for n greater than about 45.
     */
    public int fibonacciSeriesRecursive(int n) {
        requireNonNegative(n);
        if (n <= 1) {
            return n;
        }
        return fibonacciSeriesRecursive(n - 1) + fibonacciSeriesRecursive(n - 2);
    }

    private static void requireNonNegative(int n) {
        if (n < 0) {
            throw new IllegalArgumentException("n must be non negative: " + n);
        }
    }

    public static void main(String[] args) {
        FibonacciSeries fs = new FibonacciSeries();
        System.out.println(fs.fibonacciSeries(15));
        System.out.println(fs.fibonacciSeriesRecursive(15));
    }
}
