package com.corejava.interviewquestions;

/**
 * An Armstrong (narcissistic) number equals the sum of its digits each raised to the number of digits,
 * e.g. 153 = 1^3 + 5^3 + 3^3. O(d^2) for d digits.
 */
public class ArmstrongNumber {
    public static void main(String[] args) {
        for (int i : new int[]{153, 253, 9474, 0}) {
            System.out.println(i + " is " + (isArmstrongNumber(i) ? "a " : "not a ") + "Armstrong Number");
        }
    }

    static boolean isArmstrongNumber(int number) {
        if (number < 0) {
            return false;
        }
        int digits = String.valueOf(number).length();
        long sum = 0;
        for (int rest = number; rest > 0; rest /= 10) {
            sum += power(rest % 10, digits);
        }
        return sum == number;
    }

    private static long power(int base, int exponent) {
        long result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }
}
