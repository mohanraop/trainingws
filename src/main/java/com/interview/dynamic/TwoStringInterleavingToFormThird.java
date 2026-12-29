package com.interview.dynamic;

/**
 * Check whether str3 is an interleaving of str1 and str2 (keeps the relative order of both).
 * <p>
 * T[i][j] is true if str3[0..i+j) is an interleaving of str1[0..i) and str2[0..j).
 * DP: time O(m*n), space O(m*n). The recursive version is exponential.
 * <p>
 * http://www.geeksforgeeks.org/check-whether-a-given-string-is-an-interleaving-of-two-other-given-strings-set-2/
 */
public class TwoStringInterleavingToFormThird {

    public boolean isInterleavedRecursive(char[] str1, char[] str2, char[] str3, int pos1, int pos2, int pos3) {
        if (pos1 == str1.length && pos2 == str2.length && pos3 == str3.length) {
            return true;
        }

        if (pos3 == str3.length) {
            return false;
        }

        return (pos1 < str1.length && str1[pos1] == str3[pos3] && isInterleavedRecursive(str1, str2, str3, pos1 + 1, pos2, pos3 + 1))
                || (pos2 < str2.length && str2[pos2] == str3[pos3] && isInterleavedRecursive(str1, str2, str3, pos1, pos2 + 1, pos3 + 1));
    }

    public boolean isInterleaved(char[] str1, char[] str2, char[] str3) {
        if (str1.length + str2.length != str3.length) {
            return false;
        }
        boolean[][] T = new boolean[str1.length + 1][str2.length + 1];

        for (int i = 0; i < T.length; i++) {
            for (int j = 0; j < T[i].length; j++) {
                int l = i + j - 1;
                if (i == 0 && j == 0) {
                    T[i][j] = true;
                } else {
                    boolean fromStr1 = i > 0 && str1[i - 1] == str3[l] && T[i - 1][j];
                    boolean fromStr2 = j > 0 && str2[j - 1] == str3[l] && T[i][j - 1];
                    T[i][j] = fromStr1 || fromStr2;
                }
            }
        }
        return T[str1.length][str2.length];
    }

    public static void main(String[] args) {
        String str1 = "XXYM";
        String str2 = "XXZT";
        String str3 = "XXXZXYTM";
        TwoStringInterleavingToFormThird sti = new TwoStringInterleavingToFormThird();
        System.out.println(sti.isInterleaved(str1.toCharArray(), str2.toCharArray(), str3.toCharArray()));
        System.out.println(sti.isInterleavedRecursive(str1.toCharArray(), str2.toCharArray(), str3.toCharArray(), 0, 0, 0));
    }
}
