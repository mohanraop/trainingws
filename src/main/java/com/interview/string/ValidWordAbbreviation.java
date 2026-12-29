package com.interview.string;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Date 04/15/2016
 * @author mohan rao
 *
 * Given a dictionary of words, tell if the abbreviation of a word is unique: no <em>other</em> word in the
 * dictionary has the same abbreviation. The abbreviation of a word is its first letter, the number of letters in
 * between and its last letter (e.g. "internationalization" -> "i18n"); words of length up to 2 are their own
 * abbreviation.
 * <p>
 * Time complexity O(total dictionary length) to build, O(word length) per query.
 * <p>
 * https://leetcode.com/problems/unique-word-abbreviation/
 */
public class ValidWordAbbreviation {
    private final Map<String, Set<String>> wordsByAbbreviation = new HashMap<>();

    public ValidWordAbbreviation(String[] dictionary) {
        for (String word : dictionary) {
            wordsByAbbreviation.computeIfAbsent(abbreviate(word), key -> new HashSet<>()).add(word);
        }
    }

    public boolean isUnique(String word) {
        Set<String> words = wordsByAbbreviation.get(abbreviate(word));
        return words == null || (words.size() == 1 && words.contains(word));
    }

    private static String abbreviate(String word) {
        if (word.length() <= 2) {
            return word;
        }
        return word.charAt(0) + Integer.toString(word.length() - 2) + word.charAt(word.length() - 1);
    }
}
