package com.interview.multiarray;

/**
 * Cross multiply the rows of a jagged string matrix: every combination that takes one string from each row,
 * in row order. Row i of the result holds all combinations that start with str[0][i].
 * Backtracking over the rows; O(product of row lengths) combinations.
 */
public class MatrixCalculation {

    public String[][] crossMultiply(String[][] str) {
        int cols = 1;
        for (int i = 1; i < str.length; i++) {
            cols *= str[i].length;
        }
        String[][] result = new String[str[0].length][cols];
        for (int i = 0; i < str[0].length; i++) {
            StringBuilder buffer = new StringBuilder(str[0][i]);
            recur(buffer, result[i], str, 1, new int[1]);
        }
        return result;
    }

    private void recur(StringBuilder buffer, String[] resultRow, String[][] str, int currentRow, int[] next) {
        if (currentRow == str.length) {
            resultRow[next[0]++] = buffer.toString();
            return;
        }
        int length = buffer.length();
        for (String s : str[currentRow]) {
            buffer.append(s);
            recur(buffer, resultRow, str, currentRow + 1, next);
            buffer.setLength(length);
        }
    }

    public static void main(String[] args) {
        MatrixCalculation mc = new MatrixCalculation();
        String[][] str = {{"abc", "def", "gh"}, {"l", "m"}, {"p", "q", "r"}, {"x", "y"}};
        for (String[] row : mc.crossMultiply(str)) {
            System.out.println(String.join(" ", row));
        }
    }
}
