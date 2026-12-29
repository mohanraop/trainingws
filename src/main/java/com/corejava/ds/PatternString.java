package com.corejava.ds;

import java.util.Scanner;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 * Removes consecutively repeated words (case-insensitive) from each input line using a regex back-reference.
 * <pre>
 * input:  Today I have have a party.        output: Today I have a party.
 *         I and my friend sam sam is going to to dance.   I and my friend sam is going to dance.
 *         Are you you coming??                            Are you coming??
 * </pre>
 */
public class PatternString {
    // a word, followed by one or more repetitions of whitespace + the same word
    private static final Pattern REPEATED_WORD = Pattern.compile("\\b(\\w+)(?:\\s+\\1\\b)+", Pattern.CASE_INSENSITIVE);

    static String removeRepeatedWords(String line) {
        Matcher m = REPEATED_WORD.matcher(line);
        return m.replaceAll(r -> Matcher.quoteReplacement(r.group(1)));
    }

    public static void main(String[] args) {
        try (Scanner in = new Scanner(System.in)) {
            while (in.hasNextLine()) {
                System.out.println(removeRepeatedWords(in.nextLine()));
            }
        }
    }
}
