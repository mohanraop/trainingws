package com.interview.bits;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/**
 * Date 03/08/2016
 * @author mohan rao
 *
 * Find repeated sequence of length 10 in string consisting of A,C,G,T
 * Each letter is encoded in 2 bits, so a window of 10 letters is a rolling 20-bit integer.
 *
 * Time complexity is O(n)
 * Space complexity is O(n)
 *
 * https://leetcode.com/problems/repeated-dna-sequences/
 */
public class RepeatedDnaSequence {

    private static final int LENGTH = 10;
    private static final int WINDOW_MASK = 0xFFFFF; // 20 bits = 10 letters
    private static final int LETTER_MASK = 3;

    public List<String> findRepeatedDnaSequences(String s) {
        if (s.length() < LENGTH) {
            return Collections.emptyList();
        }
        Set<Integer> seen = new HashSet<>();
        Set<Integer> reported = new HashSet<>();
        List<String> result = new ArrayList<>();
        int val = 0;
        for (int i = 0; i < s.length(); i++) {
            val = add(val, s.charAt(i));
            if (i < LENGTH - 1) {
                continue;
            }
            // report a window the second time it is seen, and only once
            if (!seen.add(val) && reported.add(val)) {
                result.add(createString(val));
            }
        }
        return result;
    }

    private String createString(int input) {
        StringBuilder sb = new StringBuilder(LENGTH);
        for (int i = LENGTH - 1; i >= 0; i--) {
            sb.append(getChar(input >> (i * 2) & LETTER_MASK));
        }
        return sb.toString();
    }

    private int add(int input, char ch) {
        return (input << 2 & WINDOW_MASK) | getVal(ch);
    }

    private int getVal(char ch) {
        return switch (ch) {
            case 'A' -> 0;
            case 'C' -> 1;
            case 'G' -> 2;
            case 'T' -> 3;
            default -> throw new IllegalArgumentException("Not a DNA letter: " + ch);
        };
    }

    private char getChar(int val) {
        return switch (val) {
            case 0 -> 'A';
            case 1 -> 'C';
            case 2 -> 'G';
            case 3 -> 'T';
            default -> throw new IllegalArgumentException("Not a 2-bit value: " + val);
        };
    }

    public static void main(String[] args) {
        RepeatedDnaSequence rds = new RepeatedDnaSequence();
        System.out.println(rds.findRepeatedDnaSequences("AAAAACCCCCAAAAACCCCCCAAAAAGGGTTT"));
    }
}
