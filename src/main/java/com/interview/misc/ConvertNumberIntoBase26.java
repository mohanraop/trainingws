package com.interview.misc;

/**
 * Given a positive integer, return its corresponding column title as appear in an Excel sheet, and back.
 * This is bijective base 26 (digits 1..26, no zero), hence the n-- before taking each digit.
 * Time complexity O(log n).
 * <p>
 * https://leetcode.com/problems/excel-sheet-column-title/
 */
public class ConvertNumberIntoBase26 {

    public String numberToBase26(int n) {
        StringBuilder buff = new StringBuilder();
        while (n > 0) {
            n--;
            buff.append((char)(n % 26 + 'A'));
            n = n / 26;
        }
        return buff.reverse().toString();
    }
    
    public int base26ToNumber(String str) {
        int result = 0;
        for (char ch : str.toCharArray()) {
            result = result * 26 + (ch - 'A' + 1);
        }
        return result;
    }

    public static void main(String[] args) {
        ConvertNumberIntoBase26 cni = new ConvertNumberIntoBase26();
        System.out.println(cni.numberToBase26(704));
        System.out.println(cni.base26ToNumber("AAB"));

        System.out.println(cni.numberToBase26(52));
        System.out.println(cni.base26ToNumber("AZ"));

        System.out.println(cni.numberToBase26(13));
        System.out.println(cni.base26ToNumber("M"));

        System.out.println(cni.numberToBase26(126));
        System.out.println(cni.base26ToNumber("DV"));
    }
}
