package com.interview.recursion;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Checks whether all words can be chained into a circle where the last character of a word equals the
 * first character of the next one (and the last word links back to the first) using backtracking.
 * Time complexity O(n!) worst case, space complexity O(n).
 *
 * http://www.geeksforgeeks.org/given-array-strings-find-strings-can-chained-form-circle/
 * Test cases:
 * Empty input
 * 1 element in input
 * no chain formed
 * chain formed
 */
public class ChainWordsToFormCircle {

    public List<String> formCircle(String[] input) {
        if (input == null || input.length == 0) {
            return Collections.emptyList();
        }
        for (String word : input) {
            if (word == null || word.isEmpty()) {
                return Collections.emptyList();
            }
        }
        List<String> result = new ArrayList<>();
        // since chain is a circle any word can be the start of the chain. We make input[0] the start.
        result.add(input[0]);
        boolean[] used = new boolean[input.length];
        used[0] = true;
        if (!formCircle(input, result, used, input[0].charAt(0))) {
            return Collections.emptyList();
        }
        return result;
    }

    // keep track of the first char of the chain and compare it with the last char of the last word at the end
    private boolean formCircle(String[] input, List<String> result, boolean[] used, char firstChar) {
        String last = result.getLast();
        char lastChar = last.charAt(last.length() - 1);
        if (input.length == result.size()) {
            return firstChar == lastChar;
        }
        for (int i = 1; i < input.length; i++) {
            if (used[i] || lastChar != input[i].charAt(0)) {
                continue;
            }
            used[i] = true;
            result.add(input[i]);
            if (formCircle(input, result, used, firstChar)) {
                return true;
            }
            used[i] = false;
            result.removeLast();
        }
        return false;
    }

    public static void main(String[] args) {
        String[] notChainInput = {"geeks", "king", "seeks", "sing", "gik", "kin"};
        String[] chainInput = {"king", "gik", "geeks", "seeks", "sing"};
        ChainWordsToFormCircle cwt = new ChainWordsToFormCircle();
        for (String[] input : List.of(chainInput, notChainInput)) {
            List<String> result = cwt.formCircle(input);
            System.out.println(result.isEmpty() ? "Not able to form a chain" : String.join(" ", result));
        }
    }
}
