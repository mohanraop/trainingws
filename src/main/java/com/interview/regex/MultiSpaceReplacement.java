package com.interview.regex;

import java.util.regex.Pattern;

/** Trims leading/trailing spaces and collapses runs of inner spaces into a single space using regexes. */
public class MultiSpaceReplacement {

    private static final Pattern EDGE_SPACES = Pattern.compile("^ +| +$");
    private static final Pattern REPEATED_SPACES = Pattern.compile(" {2,}");

    public String replace(String str) {
        String trimmed = EDGE_SPACES.matcher(str).replaceAll("");
        String result = REPEATED_SPACES.matcher(trimmed).replaceAll(" ");
        System.out.println(result);
        return result;
    }

    public static void main(String[] args) {
        new MultiSpaceReplacement().replace("     This is mohan  rao  "); // "This is mohan rao"
    }
}
