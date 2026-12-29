package com.interview.array;

/**
 * Date 03/04/2016
 * @author mohan rao
 *
 * How to append minimum numbers of characters in front of string to make it a palindrome.
 *
 * The answer is determined by the longest palindromic prefix of s: the rest of the string, reversed, has to be
 * copied to the front. The longest palindromic prefix is the longest prefix of s that is also a suffix of
 * reverse(s), which KMP finds by matching s (the pattern) against reverse(s) (the text). Unlike the
 * "s + '$' + reverse(s)" trick this needs no separator character, so it works for any input characters.
 *
 * Time complexity is O(n)
 * Space complexity is O(n)
 *
 * https://leetcode.com/problems/shortest-palindrome/
 */
public class ShortestPalindrome {
    public String shortestPalindrome(String s) {
        String reversed = new StringBuilder(s).reverse().toString();
        int palindromicPrefix = kmpMatchedLength(s, reversed);
        return reversed.substring(0, s.length() - palindromicPrefix) + s;
    }

    /**
     * Runs KMP with {@code pattern} over {@code text} and returns how many characters of the pattern are matched
     * when the end of the text is reached, i.e. the longest prefix of pattern that is a suffix of text.
     */
    private int kmpMatchedLength(String pattern, String text) {
        int[] failure = failureFunction(pattern);
        int matched = 0;
        for (int i = 0; i < text.length(); i++) {
            while (matched > 0 && text.charAt(i) != pattern.charAt(matched)) {
                matched = failure[matched - 1];
            }
            if (text.charAt(i) == pattern.charAt(matched)) {
                matched++;
            }
            //pattern and text have equal length, so a full match can only happen at the last character.
        }
        return matched;
    }

    /**
     * failure[j] is the length of the longest proper prefix of pattern[0..j] that is also a suffix of it.
     */
    private int[] failureFunction(String pattern) {
        int[] failure = new int[pattern.length()];
        int length = 0;
        for (int j = 1; j < pattern.length(); j++) {
            while (length > 0 && pattern.charAt(j) != pattern.charAt(length)) {
                length = failure[length - 1];
            }
            if (pattern.charAt(j) == pattern.charAt(length)) {
                length++;
            }
            failure[j] = length;
        }
        return failure;
    }

    public static void main(String[] args) {
        ShortestPalindrome sp = new ShortestPalindrome();
        System.out.println(sp.shortestPalindrome("aacecaaa"));
        System.out.println(sp.shortestPalindrome("abcd"));
        System.out.println(sp.shortestPalindrome("a$b"));
    }
}
