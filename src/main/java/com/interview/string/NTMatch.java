package com.interview.string;

/**
 * Given an input string S, return true if S = nT, i.e. S is some substring T repeated n >= 2 times.
 * <p>
 * Returns true for: abab, abcdabcd, abcabcabc, zzxzzxzzx.
 * Returns false for: abac, abcdabbd, abcabcefg, zzxzzyzzx.
 * <p>
 * Solution: build the KMP failure function. If the longest proper prefix which is also a suffix of S has
 * length {@code lps}, the smallest period of S is {@code n - lps}. S is a repetition iff {@code lps > 0}
 * and the period divides n.
 * <p>
 * Time complexity O(n), space complexity O(n).
 */
public class NTMatch {

    public boolean match(char[] str) {
        if (str.length < 2) {
            return false;
        }
        int[] kmp = buildKMP(str);
        int lps = kmp[str.length - 1];
        int period = str.length - lps;
        return lps > 0 && str.length % period == 0;
    }

    private int[] buildKMP(char[] str) {
        int[] result = new int[str.length];
        int len = 0;
        int i = 1;
        while (i < str.length) {
            if (str[i] == str[len]) {
                result[i++] = ++len;
            } else if (len != 0) {
                len = result[len - 1];
            } else {
                result[i++] = 0;
            }
        }
        return result;
    }

    public static void main(String[] args) {
        NTMatch ntMatch = new NTMatch();
        System.out.println(ntMatch.match("bababababa".toCharArray())); // true
        System.out.println(ntMatch.match("abcabcefg".toCharArray()));  // false
    }
}
