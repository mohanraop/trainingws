package com.interview.bits;

import java.util.Arrays;
import java.util.Comparator;

/**
 * Date 04/21/2016
 * @author mohan rao
 *
 * Given a string array words, find the maximum value of length(word[i]) * length(word[j]) where the two words
 * do not share common letters. You may assume that each word will contain only lower case letters.
 * If no such two words exist, return 0.
 *
 * Each word is encoded as a 26-bit letter mask, so "no common letters" is (mask1 & mask2) == 0.
 *
 * Space complexity O(n)
 * Time complexity O(n^2) (plus O(total letters) to build the masks)
 *
 * https://leetcode.com/problems/maximum-product-of-word-lengths/
 */
public class MaxProductWordLength {

    public int maxProduct(String[] words) {
        int max = 0;
        // sort a copy, longest first, so the caller's array is not reordered
        words = words.clone();
        Arrays.sort(words, Comparator.comparingInt(String::length).reversed());
        int[] masks = new int[words.length];
        for (int i = 0; i < masks.length; i++) {
            for (char c : words[i].toCharArray()) {
                masks[i] |= 1 << (c - 'a');
            }
        }
        for (int i = 0; i < masks.length; i++) {
            if (words[i].length() * words[i].length() <= max) {
                break; // pruning: no later pair can beat max
            }
            for (int j = i + 1; j < masks.length; j++) {
                if ((masks[i] & masks[j]) == 0) {
                    max = Math.max(max, words[i].length() * words[j].length());
                    break; // pruning: later words are shorter, so this is the best partner for i
                }
            }
        }
        return max;
    }
}
