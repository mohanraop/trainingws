package com.interview.dynamic;

/**
 * Date 02/11/2016
 * @author mohan rao
 *
 * Wild card matching with ? (any single character) and * (any sequence, including empty).
 * DP: T[i][j] is true when str[0..i) matches pattern[0..j). Time O(m*n), space O(m*n).
 * The recursive version is exponential in the worst case.
 *
 * Reference
 * https://leetcode.com/problems/wildcard-matching/
 */
public class WildCardMatching {
    public boolean isMatch(String s, String p) {
        char[] str = s.toCharArray();
        char[] pattern = p.toCharArray();

        //replace multiple * with one *
        //e.g a**b***c --> a*b*c
        int writeIndex = 0;
        boolean isFirst = true;
        for (char c : pattern) {
            if (c == '*') {
                if (isFirst) {
                    pattern[writeIndex++] = c;
                    isFirst = false;
                }
            } else {
                pattern[writeIndex++] = c;
                isFirst = true;
            }
        }

        boolean[][] T = new boolean[str.length + 1][writeIndex + 1];

        T[0][0] = true;
        //a leading * can match the empty string
        if (writeIndex > 0 && pattern[0] == '*') {
            T[0][1] = true;
        }

        for (int i = 1; i < T.length; i++) {
            for (int j = 1; j < T[0].length; j++) {
                if (pattern[j - 1] == '?' || str[i - 1] == pattern[j - 1]) {
                    T[i][j] = T[i - 1][j - 1];
                } else if (pattern[j - 1] == '*') {
                    //* consumes one more character, or matches empty
                    T[i][j] = T[i - 1][j] || T[i][j - 1];
                }
            }
        }

        return T[str.length][writeIndex];
    }

    /**
     * Recursive and slow version of wild card matching.
     */
    public boolean isMatchRecursive(String s, String p) {
        return isMatchRecursiveUtil(s.toCharArray(), p.toCharArray(), 0, 0);
    }

    private boolean isMatchRecursiveUtil(char[] text, char[] pattern, int pos1, int pos2) {
        if (pos2 == pattern.length) {
            return text.length == pos1;
        }

        if (pattern[pos2] != '*') {
            if (pos1 < text.length && (text[pos1] == pattern[pos2] || pattern[pos2] == '?')) {
                return isMatchRecursiveUtil(text, pattern, pos1 + 1, pos2 + 1);
            }
            return false;
        }
        //if we have a***b then skip to the last *
        while (pos2 < pattern.length - 1 && pattern[pos2 + 1] == '*') {
            pos2++;
        }
        //let * match text[pos1..k) for every k from pos1 to the end of text
        for (int k = pos1; k <= text.length; k++) {
            if (isMatchRecursiveUtil(text, pattern, k, pos2 + 1)) {
                return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        WildCardMatching wcm = new WildCardMatching();
        System.out.println(wcm.isMatch("xbylmz", "x?y*z"));
        System.out.println(wcm.isMatchRecursive("xbylmz", "x?y*z"));
    }
}
