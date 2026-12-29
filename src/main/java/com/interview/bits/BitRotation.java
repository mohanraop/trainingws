package com.interview.bits;

/**
 * Rotate the bits of a byte left by d positions. O(1).
 * http://www.geeksforgeeks.org/rotate-bits-of-an-integer/
 */
public class BitRotation {

    public byte rotateLeft(byte num, int d) {
        // mask to 8 bits first: a negative byte is sign-extended to int, which would leak 1s into the result
        int value = num & 0xFF;
        d = Math.floorMod(d, 8);
        return (byte) ((value << d) | (value >>> (8 - d)));
    }

    public static void main(String[] args) {
        BitRotation br = new BitRotation();
        System.out.println(br.rotateLeft((byte) 28, 2));    // 00011100 -> 01110000 = 112
        System.out.println(br.rotateLeft((byte) -128, 2));  // 10000000 -> 00000010 = 2
    }
}
