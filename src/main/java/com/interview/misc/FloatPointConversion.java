package com.interview.misc;

/**
 * Convert a string in scientific notation into a double without using library parsing.
 * e.g
 * -99.01E-2 -> -.9901
 * 845.67E2  -> 84567.0
 * <p>
 * The mantissa digits are accumulated as a long and divided by 10^(digits after the dot); the exponent is an
 * optionally signed integer.
 * <p>
 * http://www.careercup.com/question?id=4901629824335872
 */
public class FloatPointConversion {

    public double convert(String input) {
        int e = input.indexOf('E');
        if (e < 0) {
            e = input.indexOf('e');
        }
        double number = toDouble(e < 0 ? input : input.substring(0, e));
        double power = e < 0 ? 0 : toDouble(input.substring(e + 1));
        return number * Math.pow(10, power);
    }

    private double toDouble(String number) {
        boolean isNeg = false;
        if (number.startsWith("-") || number.startsWith("+")) {
            isNeg = number.charAt(0) == '-';
            number = number.substring(1);
        }
        long result = 0;
        long pow = 1;
        boolean foundDot = false;
        for (char ch : number.toCharArray()) {
            if (ch == '.') {
                foundDot = true;
                continue;
            }
            if (ch < '0' || ch > '9') {
                throw new NumberFormatException("Invalid character '" + ch + "' in " + number);
            }
            if (foundDot) {
                pow *= 10;
            }
            result = result * 10 + (ch - '0');
        }
        double doubleResult = (double) result / pow;
        return isNeg ? -doubleResult : doubleResult;
    }

    public static void main(String[] args) {
        FloatPointConversion fpc = new FloatPointConversion();
        System.out.println(fpc.convert("-99.01E-2"));
        System.out.println(fpc.convert("845.67E2"));
        System.out.println(fpc.convert("99.01E-1"));
        System.out.println(fpc.convert("1.5E+3"));
    }
}
