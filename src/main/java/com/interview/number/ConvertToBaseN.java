package com.interview.number;

/**
 * Convert a non-negative decimal number into base 2..10, returning the digits of the result read as a decimal
 * number (e.g. 13 in base 9 is 14). Time complexity O(log_base(num)).
 * Throws ArithmeticException if the result does not fit in an int.
 */
public class ConvertToBaseN {

    int baseN(int num, int base) {
        if (base < 2 || base > 10) {
            throw new IllegalArgumentException("base must be between 2 and 10");
        }
        if (num < 0) {
            throw new IllegalArgumentException("num must be non-negative");
        }
        int result = 0;
        int pow = 1;
        while (num > 0) {
            result = Math.addExact(result, Math.multiplyExact(pow, num % base));
            num /= base;
            if (num > 0) {
                pow = Math.multiplyExact(pow, 10);
            }
        }
        return result;
    }

    public static void main(String[] args) {
        ConvertToBaseN ctb = new ConvertToBaseN();
        System.out.println(ctb.baseN(13, 9));
    }
}
