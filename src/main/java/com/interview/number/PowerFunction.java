package com.interview.number;

/**
 * Date 03/13/2016
 * @author mohan rao
 *
 * Find x raised to the power n using exponentiation by squaring.
 *
 * Time complexity O(logn)
 * Space complexity O(1) for the iterative version, O(logn) for the recursive one
 *
 * https://leetcode.com/problems/powx-n/
 * http://www.geeksforgeeks.org/write-a-c-program-to-calculate-powxn/
 */
public class PowerFunction {

    /**
     * Recursive: n^m = (n^(m/2))^2, times n if m is odd. Overflows silently like regular int multiplication.
     */
    public int power(int n, int m){
        if(m < 0){
            throw new IllegalArgumentException("Negative exponent does not give an integer result");
        }
        if(m == 0){
            return 1;
        }
        int pow = power(n,m/2);
        if(m % 2 ==0){
            return pow*pow;
        }else{
            return n*pow*pow;
        }
    }

    /**
     * Iterative: walk the bits of n from least significant; x holds x^(2^i) and is multiplied into the result
     * whenever bit i is set. A long copy of n handles Integer.MIN_VALUE when negating.
     */
    public double powerUsingBit(double x, int n) {
        long r = n;
        if (r < 0) {
            x = 1 / x;
            r = -r;
        }
        double result = 1;
        while (r > 0) {
            if ((r & 1) != 0) {
                result *= x;
            }
            x *= x;
            r >>= 1;
        }
        return result;
    }

    public static void main(String[] args){
        PowerFunction pf = new PowerFunction();
        System.out.println(pf.power(3, 5));
        System.out.println(pf.powerUsingBit(2, -3));
    }
}
