package com.interview.number;

/**
 * Divide a non-negative number by a positive divisor without using the division operator.
 * <p>
 * {@link #divide(int, int)} and {@link #divideRec(int, int)} subtract the divisor repeatedly: O(quotient).
 * {@link #efficientDivide(int, int)} and {@link #efficientDivideRec(int, int)} subtract the largest
 * divisor * 2^k that still fits, which is O(log^2(quotient)).
 */
public class DivisionWithoutDivisionOperator {

    public record Pair(int quotient, int remainder) {
    }

    private static void validate(int number, int divisor) {
        if (divisor <= 0) {
            throw new IllegalArgumentException("divisor must be positive");
        }
        if (number < 0) {
            throw new IllegalArgumentException("number must be non-negative");
        }
    }

    public Pair divide(int number, int divisor) {
        validate(number, divisor);
        int quotient = 0;
        while (number >= divisor) {
            number -= divisor;
            quotient++;
        }
        return new Pair(quotient, number);
    }

    public int divideRec(int number, int divisor) {
        validate(number, divisor);
        if (number < divisor) {
            return 0;
        }
        return divideRec(number - divisor, divisor) + 1;
    }

    public Pair efficientDivide(int dividend, int divisor) {
        validate(dividend, divisor);
        int q = 0;
        while (divisor <= dividend) {
            // find the largest divisor * 2^k that is <= dividend; long avoids overflow while doubling
            long currentDivisor = divisor;
            int quotient = 1;
            while (currentDivisor << 1 <= dividend) {
                currentDivisor <<= 1;
                quotient <<= 1;
            }
            dividend -= (int) currentDivisor;
            q += quotient;
        }
        return new Pair(q, dividend);
    }

    public int efficientDivideRec(int dividend, int divisor) {
        validate(dividend, divisor);
        if (divisor > dividend) {
            return 0;
        }
        long currentDivisor = divisor;
        int quotient = 1;
        while (currentDivisor << 1 <= dividend) {
            currentDivisor <<= 1;
            quotient <<= 1;
        }
        return quotient + efficientDivideRec(dividend - (int) currentDivisor, divisor);
    }

    public static void main(String[] args) {
        DivisionWithoutDivisionOperator dd = new DivisionWithoutDivisionOperator();
        Pair p = dd.efficientDivide(95, 4);
        System.out.println(p.quotient() + " " + p.remainder());   // 23 3
        System.out.println(dd.efficientDivide(12, 4));            // quotient 3, remainder 0
        System.out.println(dd.efficientDivideRec(135, 12));       // 11
    }
}
