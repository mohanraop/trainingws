package com.interview.recursion;

/**
 * Prints every letter combination a phone number can represent on a standard phone keypad
 * (2 = abc, 3 = def, ..., 7 = pqrs, 8 = tuv, 9 = wxyz). 0 and 1 have no letters and stand for themselves.
 * Time complexity O(4^n * n), space complexity O(n).
 *
 * http://stackoverflow.com/questions/2344496/how-can-i-print-out-all-possible-letter-combinations-a-given-phone-number-can-re
 */
public class KeyPadPermutation {

    private static final String[] KEYPAD = {"0", "1", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};

    public void permute(int[] input) {
        char[] result = new char[input.length];
        permute(input, 0, result);
    }

    private void permute(int[] input, int pos, char[] result) {
        if (pos == input.length) {
            System.out.println(new String(result));
            return;
        }
        for (char ch : getCharSetForNumber(input[pos])) {
            result[pos] = ch;
            permute(input, pos + 1, result);
        }
    }

    private char[] getCharSetForNumber(int num) {
        if (num < 0 || num > 9) {
            throw new IllegalArgumentException("Not a keypad digit: " + num);
        }
        return KEYPAD[num].toCharArray();
    }

    public static void main(String[] args) {
        int[] input = {2, 3, 1, 7};
        KeyPadPermutation kpp = new KeyPadPermutation();
        kpp.permute(input);
    }
}
