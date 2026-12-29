package com.interview.misc;

/**
 * Convert between roman numerals and decimal numbers.
 * <p>
 * To roman: greedily emit the largest symbol (including the subtractive pairs CM, CD, XC, XL, IX, IV) that
 * fits. To decimal: add each symbol's value, subtracting it instead when a larger symbol follows.
 * <p>
 * Test cases: smaller number appearing before bigger number unless it is representing one less.
 * VL is incorrect since XL should be used to represent 90
 * chars not used in roman representation is used
 * http://www.onlineconversion.com/roman_numerals_advanced.htm
 */
public class RomanNumberToDecimal {

    private static final int[] VALUES = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
    private static final String[] SYMBOLS = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};

    public String converToRoman(int decimal) {
        StringBuilder buffer = new StringBuilder();
        for (int i = 0; i < VALUES.length && decimal > 0; i++) {
            while (decimal >= VALUES[i]) {
                buffer.append(SYMBOLS[i]);
                decimal -= VALUES[i];
            }
        }
        return buffer.toString();
    }

    public int convertToDecimal(char[] roman) {
        int decimal = 0;
        for (int i = 0; i < roman.length; i++) {
            int value = literal(roman[i]);
            if (i < roman.length - 1 && value < literal(roman[i + 1])) {
                decimal -= value;
            } else {
                decimal += value;
            }
        }
        return decimal;
    }

    private int literal(char ch) {
        return switch (ch) {
            case 'I' -> 1;
            case 'V' -> 5;
            case 'X' -> 10;
            case 'L' -> 50;
            case 'C' -> 100;
            case 'D' -> 500;
            case 'M' -> 1000;
            default -> throw new IllegalArgumentException("Not a roman numeral: " + ch);
        };
    }

    public static void main(String[] args) {
        RomanNumberToDecimal rnd = new RomanNumberToDecimal();
        System.out.println(rnd.convertToDecimal("XX".toCharArray()));
        System.out.println(rnd.convertToDecimal("XCIX".toCharArray()));
        System.out.println(rnd.convertToDecimal("MLXIX".toCharArray()));
        System.out.println(rnd.convertToDecimal("MMDXLIII".toCharArray()));

        System.out.println(rnd.converToRoman(20));
        System.out.println(rnd.converToRoman(99));
        System.out.println(rnd.converToRoman(1069));
        System.out.println(rnd.converToRoman(2543));
    }
}
