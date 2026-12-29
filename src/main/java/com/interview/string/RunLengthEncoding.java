package com.interview.string;

/**
 * Run length encoding: "AAABBC" becomes "A3B2C1".
 * <p>
 * Time complexity O(n), space complexity O(1) besides the output array, which must be large enough
 * (2 * n always suffices).
 */
public class RunLengthEncoding {

    private int writeCounter(char[] result, int current, int counter) {
        for (char digit : Integer.toString(counter).toCharArray()) {
            result[current++] = digit;
        }
        return current;
    }

    /**
     * Encodes {@code str} into {@code result} and returns the number of characters written.
     */
    public int encoding(char[] str, char[] result) {
        if (str.length == 0) {
            return 0;
        }
        char pickedChar = str[0];
        int current = 0;
        int counter = 1;
        for (int i = 1; i < str.length; i++) {
            if (str[i] == pickedChar) {
                counter++;
            } else {
                result[current++] = pickedChar;
                current = writeCounter(result, current, counter);
                pickedChar = str[i];
                counter = 1;
            }
        }
        result[current++] = pickedChar;
        return writeCounter(result, current, counter);
    }

    public static void main(String[] args) {
        String str = "AAAAAAAAAAAAABBCDDEEEEE";
        char[] result = new char[str.length() * 2];
        int length = new RunLengthEncoding().encoding(str.toCharArray(), result);
        System.out.println(new String(result, 0, length));
    }
}
