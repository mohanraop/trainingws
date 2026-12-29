package com.interview.dynamic;

/**
 * Date 06/24/2015
 * @author mohan rao
 *
 * Write a program to perform regex matching with * an .
 * ('.' matches any single character, 'x*' matches zero or more 'x'.)
 * DP version: time O(m*n), space O(m*n). Recursive version is exponential in the worst case.
 *
 * References : http://leetcode.com/2011/09/regular-expression-matching.html
 */
public class RegexMatching {

    public boolean matchRegexRecursive(char[] str, char[] pattern) {
        return matchRegexRecursive(str, pattern, 0, 0);
    }

    private boolean matchRegexRecursive(char[] text, char[] pattern, int pos1, int pos2) {
        //if pos2 has reached end of pattern means pos1 should also reach end of text for match
        //to happen
        if (pos2 == pattern.length) {
            return pos1 == text.length;
        }

        //if next character is not * means either current value at pattern and text should be same
        //or current value at pattern should be . in which case you can skip one character of text
        if (pos2 == pattern.length - 1 || pattern[pos2 + 1] != '*') {
            return pos1 < text.length
                    && (text[pos1] == pattern[pos2] || pattern[pos2] == '.')
                    && matchRegexRecursive(text, pattern, pos1 + 1, pos2 + 1);
        }

        //if we have case like abc and ad*bc so here we totally skip d*
        if (matchRegexRecursive(text, pattern, pos1, pos2 + 2)) {
            return true;
        }

        //For case like abbc and ab*c match first b with b* and then next b to c. If that does not work out
        //then try next b with b* and then c with c and so on.
        //if pattern current val is . then skip one character at time from text till we either reach end of text
        //or a match is found
        while (pos1 < text.length && (text[pos1] == pattern[pos2] || pattern[pos2] == '.')) {
            if (matchRegexRecursive(text, pattern, pos1 + 1, pos2 + 2)) {
                return true;
            }
            pos1++;
        }
        return false;
    }

    /**
     * Dynamic programming technique for regex matching.
     * T[i][j] is true when text[0..i) matches pattern[0..j).
     */
    public boolean matchRegex(char[] text, char[] pattern) {
        if (pattern.length > 0 && pattern[0] == '*') {
            throw new IllegalArgumentException("Pattern cannot start with *");
        }
        boolean[][] T = new boolean[text.length + 1][pattern.length + 1];

        T[0][0] = true;
        //Deals with patterns like a* or a*b* or a*b*c*
        for (int i = 1; i < T[0].length; i++) {
            if (pattern[i - 1] == '*') {
                T[0][i] = T[0][i - 2];
            }
        }

        for (int i = 1; i < T.length; i++) {
            for (int j = 1; j < T[0].length; j++) {
                if (pattern[j - 1] == '.' || pattern[j - 1] == text[i - 1]) {
                    T[i][j] = T[i - 1][j - 1];
                } else if (pattern[j - 1] == '*') {
                    //zero occurrences of the starred char
                    T[i][j] = T[i][j - 2];
                    //or one more occurrence if it matches the current text char
                    if (pattern[j - 2] == '.' || pattern[j - 2] == text[i - 1]) {
                        T[i][j] = T[i][j] || T[i - 1][j];
                    }
                }
            }
        }
        return T[text.length][pattern.length];
    }

    public static void main(String[] args) {
        RegexMatching rm = new RegexMatching();
        String[][] cases = {
                {"mohan", "mohan"},
                {"Tusha", "mohan*a*b*"},
                {"", "a*b*"},
                {"abbbbccc", "a*ab*bbbbc*"},
                {"abbbbccc", "aa*bbb*bbbc*"},
                {"abbbbccc", ".*bcc"},
                {"abbbbccc", ".*bcc*"},
                {"aaa", "ab*a*c*a"},
                {"aa", "a*"},
        };
        for (String[] c : cases) {
            System.out.println(c[0] + " ~ " + c[1] + " : "
                    + rm.matchRegexRecursive(c[0].toCharArray(), c[1].toCharArray()) + " "
                    + rm.matchRegex(c[0].toCharArray(), c[1].toCharArray()));
        }
    }
}
