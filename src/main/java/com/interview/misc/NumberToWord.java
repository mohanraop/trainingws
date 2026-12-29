package com.interview.misc;

/**
 * Convert a number into words, e.g. 8192 -> "Eight Thousand One Hundred Ninety Two".
 * <p>
 * Split the number into groups of three digits (billions, millions, thousands, units); each group is spelled
 * out as hundreds plus a tens part, followed by the group's scale word.
 * <p>
 * Time complexity O(1) (at most 4 groups).
 *
 * Reference
 * https://leetcode.com/problems/integer-to-english-words/
 */
public class NumberToWord {

    private static final int BILLION = 1_000_000_000;
    private static final int MILLION = 1_000_000;
    private static final int THOUSAND = 1000;

    public String numberToWords(int num) {
        if (num == 0) {
            return toString(0).trim();
        }
        StringBuilder buffer = new StringBuilder();
        // long so that negating Integer.MIN_VALUE does not overflow
        long number = num;
        if (number < 0) {
            buffer.append("Minus");
            number = -number;
        }
        for (int scale : new int[]{BILLION, MILLION, THOUSAND}) {
            if (number >= scale) {
                buffer.append(hundredsPart((int) (number / scale))).append(toString(scale));
                number %= scale;
            }
        }
        buffer.append(hundredsPart((int) number));
        return buffer.toString().trim();
    }

    private String hundredsPart(int number) {
        if (number == 0) {
            return "";
        }
        if (number <= 99) {
            return tenthPart(number);
        }
        return toString(number / 100) + toString(100) + tenthPart(number % 100);
    }

    private String tenthPart(int number) {
        if (number == 0) {
            return "";
        }
        if (number <= 19) {
            return toString(number);
        }
        int second = number % 10;
        return toString(number - second) + (second != 0 ? toString(second) : "");
    }

    private String toString(int number) {
        return switch (number) {
            case 0 -> " Zero";
            case 1 -> " One";
            case 2 -> " Two";
            case 3 -> " Three";
            case 4 -> " Four";
            case 5 -> " Five";
            case 6 -> " Six";
            case 7 -> " Seven";
            case 8 -> " Eight";
            case 9 -> " Nine";
            case 10 -> " Ten";
            case 11 -> " Eleven";
            case 12 -> " Twelve";
            case 13 -> " Thirteen";
            case 14 -> " Fourteen";
            case 15 -> " Fifteen";
            case 16 -> " Sixteen";
            case 17 -> " Seventeen";
            case 18 -> " Eighteen";
            case 19 -> " Nineteen";
            case 20 -> " Twenty";
            case 30 -> " Thirty";
            case 40 -> " Forty";
            case 50 -> " Fifty";
            case 60 -> " Sixty";
            case 70 -> " Seventy";
            case 80 -> " Eighty";
            case 90 -> " Ninety";
            case 100 -> " Hundred";
            case THOUSAND -> " Thousand";
            case MILLION -> " Million";
            case BILLION -> " Billion";
            default -> throw new IllegalArgumentException("No single word for " + number);
        };
    }

    public static void main(String[] args) {
        NumberToWord ntw = new NumberToWord();
        int[] numbers = {8000, 8192, 8112, 504, 565100, 6721157, -106721157, 106070571, -92, 0, 1212121451, 13,
                Integer.MIN_VALUE};
        for (int number : numbers) {
            System.out.println(ntw.numberToWords(number));
        }
    }
}
