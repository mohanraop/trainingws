package com.interview.number;

/**
 * GCD (greatest common divisor) using Euclid's algorithm: gcd(a, b) = gcd(b mod a, a).
 * Co-prime numbers are numbers whose GCD is 1.
 * <p>
 * Time complexity O(log(min(a, b))). Inputs are expected to be non-negative.
 */
public class EuclideanAlgoForGCD {

    public int gcd(int num1, int num2) {
        while (num1 != 0) {
            int temp = num1;
            num1 = num2 % num1;
            num2 = temp;
        }
        return num2;
    }

    /**
     * Recursive version. Works for arguments in either order: if num1 > num2 the first call swaps them.
     */
    public int gcdRec(int num1, int num2) {
        if (num1 == 0) {
            return num2;
        }
        return gcdRec(num2 % num1, num1);
    }

    public static void main(String[] args) {
        EuclideanAlgoForGCD ea = new EuclideanAlgoForGCD();
        int gcd = ea.gcd(956, 1044);
        if (gcd == 1) {
            System.out.println("Co prime numbers");
        } else {
            System.out.println("Not co-prime numbers, gcd is " + gcd);
        }
    }
}
