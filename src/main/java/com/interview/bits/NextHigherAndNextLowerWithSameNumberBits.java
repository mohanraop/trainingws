package com.interview.bits;

/**
 * Exercise 5.3 150 qs
 * For a positive integer, find the next higher and the next lower number with the same number of 1 bits.
 *
 * Next higher: let c0 = trailing zeros and c1 = the run of ones above them. Flip the 0 at position
 * p = c0 + c1 to 1, clear all bits below p, then put c1 - 1 ones at the bottom.
 * Next lower: let c1 = trailing ones and c0 = the run of zeros above them. Flip the 1 at position
 * p = c0 + c1 to 0, clear all bits below p, then put c1 + 1 ones directly below p.
 *
 * O(number of bits). Returns -1 when no such positive int exists.
 */
public class NextHigherAndNextLowerWithSameNumberBits {

    public int nextHigher(int n) {
        if (n <= 0) {
            return -1;
        }
        int c = n;
        int c0 = 0;
        int c1 = 0;
        while ((c & 1) == 0) {
            c0++;
            c >>= 1;
        }
        while ((c & 1) == 1) {
            c1++;
            c >>= 1;
        }
        int p = c0 + c1;
        // bit 31 is the sign bit, so there is no larger positive int with the same bit count
        if (p == 31) {
            return -1;
        }
        n |= 1 << p;
        n &= ~((1 << p) - 1);
        n |= (1 << (c1 - 1)) - 1;
        return n;
    }

    public int nextLower(int n) {
        if (n <= 0) {
            return -1;
        }
        int c = n;
        int c0 = 0;
        int c1 = 0;
        while ((c & 1) == 1) {
            c1++;
            c >>= 1;
        }
        if (c == 0) {
            // n is 0...0111: already the smallest number with this many ones
            return -1;
        }
        while ((c & 1) == 0) {
            c0++;
            c >>= 1;
        }
        int p = c0 + c1;
        n &= -1 << (p + 1);
        int ones = (1 << (c1 + 1)) - 1;
        n |= ones << (c0 - 1);
        return n;
    }

    public static void main(String[] args) {
        NextHigherAndNextLowerWithSameNumberBits nhn = new NextHigherAndNextLowerWithSameNumberBits();
        System.out.println(nhn.nextHigher(94));  // 1011110 -> 1100111 = 103
        System.out.println(nhn.nextHigher(28));  // 11100 -> 100011 = 35
        System.out.println(nhn.nextLower(10));   // 1010 -> 1001 = 9
        System.out.println(nhn.nextLower(35));   // 100011 -> 11100 = 28
        System.out.println(nhn.nextLower(7));    // none -> -1
    }
}
