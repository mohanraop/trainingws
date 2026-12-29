package com.interview.bits;

/**
 * Smallest power of 2 greater than or equal to num: repeatedly clear the lowest set bit until one bit is
 * left, then shift it left once. O(number of set bits).
 * http://www.geeksforgeeks.org/next-power-of-2/
 */
public class NextPowerOf2 {

    public int nextPowerOf2(int num) {
        if (num <= 1) {
            return 1;
        }
        if ((num & (num - 1)) == 0) {
            return num;
        }
        if (num > 1 << 30) {
            throw new ArithmeticException("next power of 2 of " + num + " does not fit in an int");
        }
        while ((num & (num - 1)) != 0) {
            num &= num - 1;
        }
        return num << 1;
    }

    public static void main(String[] args) {
        NextPowerOf2 np = new NextPowerOf2();
        for (int n : new int[]{0, 4, 5, 1000}) {
            System.out.println(n + " -> " + np.nextPowerOf2(n));
        }
    }
}
