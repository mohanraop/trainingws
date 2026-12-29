package com.interview.bits;

/**
 * Exercise 5.1 150 qs
 * Insert M into N so that M occupies bits i through j (inclusive): clear those bits of N, then OR in M << i.
 * Assumes M fits in j - i + 1 bits. O(1).
 */
public class InsertMintoNiTojBits {

    public int insert(int M, int N, int i, int j) {
        if (i < 0 || j > 31 || i > j) {
            throw new IllegalArgumentException("need 0 <= i <= j <= 31");
        }
        // j - i + 1 ones shifted to start at bit i (>>> also handles the full 32-bit width)
        int mask = (-1 >>> (31 - (j - i))) << i;
        return (N & ~mask) | (M << i & mask);
    }

    public static void main(String[] args) {
        InsertMintoNiTojBits imn = new InsertMintoNiTojBits();
        System.out.println(imn.insert(35, 0, 3, 8)); // 280
        // N = 11111111, insert 000 at bits 2..4 -> 11100011
        System.out.println(Integer.toBinaryString(imn.insert(0, 0xFF, 2, 4)));
    }
}
