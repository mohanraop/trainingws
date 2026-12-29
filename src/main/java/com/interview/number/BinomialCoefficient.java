package com.interview.number;

/**
 * Compute the binomial coefficient C(n, k) in O(k) time and O(1) space using
 * C(n, k) = n * (n-1) * ... * (n-k+1) / (1 * 2 * ... * k), dividing after every multiplication
 * (each intermediate value is itself a binomial coefficient, so the division is exact).
 * <p>
 * Test cases: k is 0, k or n negative, k greater than n.
 * <p>
 * http://www.geeksforgeeks.org/space-and-time-efficient-binomial-coefficient/
 */
public class BinomialCoefficient {

    public int calculate(int n, int k) {
        if (k < 0 || n < 0 || k > n) {
            return 0;
        }
        if (k > n - k) {
            k = n - k;
        }
        long result = 1;
        for (int i = 0; i < k; i++) {
            result = result * (n - i) / (i + 1);
        }
        return Math.toIntExact(result);
    }

    public static void main(String[] args) {
        BinomialCoefficient bc = new BinomialCoefficient();
        System.out.println(bc.calculate(8, 3)); // 56
    }
}
