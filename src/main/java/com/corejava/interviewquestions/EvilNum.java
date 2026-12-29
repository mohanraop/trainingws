package com.corejava.interviewquestions;

/** An evil number is a non-negative integer with an even number of 1s in its binary form. O(log n). */
public class EvilNum {
    public static void main(String[] args) {
        for (int i : new int[]{16, 15, 0, 3}) {
            System.out.println(i + (isEvil(i) ? " is evil number" : " is not evil number"));
        }
    }

    static boolean isEvil(int i) {
        if (i < 0) {
            throw new IllegalArgumentException("evil numbers are defined for non-negative integers: " + i);
        }
        return binary(i) % 2 == 0;
    }

    /** Number of 1 bits in {@code i}, counted one bit at a time. */
    public static int binary(int i) {
        int count = 0;
        for (int bits = i; bits != 0; bits >>>= 1) {
            count += bits & 1;
        }
        return count;
    }
}
