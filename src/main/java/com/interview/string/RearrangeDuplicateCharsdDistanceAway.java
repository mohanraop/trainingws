package com.interview.string;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Set;

/**
 * Rearrange a string so that all same characters are at least d distance away.
 * <p>
 * {@link #rearrangeExactKDistanceAway(char[], int)} is the greedy solution: take characters in decreasing order
 * of frequency (max heap) and place each one at the first free position p and then at p + d, p + 2d, ...
 * Time complexity O(n + m log m) for m distinct characters (plus O(n) per character to find the first free slot).
 * <p>
 * {@link #rearrangeAtleastkDistanceAway(char[], int)} is an exponential backtracking solution.
 * <p>
 * Both methods write the result into the input array; the character '\0' is used to mark free slots.
 * <p>
 * http://www.geeksforgeeks.org/rearrange-a-string-so-that-all-same-characters-become-at-least-d-distance-away/
 */
public class RearrangeDuplicateCharsdDistanceAway {

    private static final class CharCount implements Comparable<CharCount> {
        private final char ch;
        private int count;

        CharCount(char ch, int count) {
            this.ch = ch;
            this.count = count;
        }

        @Override
        public String toString() {
            return "CharCount [ch=" + ch + ", count=" + count + "]";
        }

        /** Orders by descending count, so a PriorityQueue acts as a max heap. */
        @Override
        public int compareTo(CharCount cc) {
            return Integer.compare(cc.count, this.count);
        }
    }

    private Map<Character, Integer> countAndClear(char[] input) {
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < input.length; i++) {
            map.merge(input[i], 1, Integer::sum);
            input[i] = 0;
        }
        return map;
    }

    public boolean rearrangeExactKDistanceAway(char[] input, int d) {
        PriorityQueue<CharCount> heap = new PriorityQueue<>();
        countAndClear(input).forEach((ch, count) -> heap.add(new CharCount(ch, count)));

        while (!heap.isEmpty()) {
            CharCount cc = heap.poll();
            int i = 0;
            while (i < input.length && input[i] != 0) {
                i++;
            }
            if (i == input.length) {
                return false;
            }
            while (cc.count > 0 && i < input.length) {
                input[i] = cc.ch;
                i = i + d;
                cc.count--;
            }
            if (cc.count > 0) {
                return false;
            }
        }
        return true;
    }

    private void removeInfeasibleCharacters(char[] output, int k, int pos, Set<Character> allChars) {
        for (int i = pos - 1; i > pos - k && i >= 0; i--) {
            allChars.remove(output[i]);
        }
    }

    public boolean rearrangeAtleastkDistanceAway(char[] input, int k) {
        return rearrangeAtleastkDistanceAway(countAndClear(input), input, 0, k);
    }

    public boolean rearrangeAtleastkDistanceAway(Map<Character, Integer> charCount, char[] output, int pos, int k) {
        if (pos == output.length && charCount.isEmpty()) {
            return true;
        }
        Set<Character> allChars = new HashSet<>(charCount.keySet());
        removeInfeasibleCharacters(output, k, pos, allChars);
        for (char ch : allChars) {
            output[pos] = ch;
            int c = charCount.get(ch);
            if (c == 1) {
                charCount.remove(ch);
            } else {
                charCount.put(ch, c - 1);
            }
            if (rearrangeAtleastkDistanceAway(charCount, output, pos + 1, k)) {
                return true;
            }
            charCount.put(ch, c);
        }
        return false;
    }

    public static void main(String[] args) {
        char[] input = "ABBACCCCDD".toCharArray();
        RearrangeDuplicateCharsdDistanceAway rdc = new RearrangeDuplicateCharsdDistanceAway();
        if (rdc.rearrangeAtleastkDistanceAway(input, 3)) {
            System.out.println(new String(input));
        } else {
            System.out.println("Not possible");
        }
        input = "AAABBC".toCharArray();
        System.out.println(rdc.rearrangeExactKDistanceAway(input, 2) ? new String(input) : "Not possible");
    }
}
