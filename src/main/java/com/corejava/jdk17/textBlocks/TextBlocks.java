package com.corejava.jdk17.textBlocks;

/** A text block produces the same String as the equivalent escaped literal; both are interned compile-time constants. */
public class TextBlocks {
    public static void main(String[] args) {
        String str = "abc\n" +
                "def";
        String tb = """
                abc
                def""";
        System.out.println("str = " + str);
        System.out.println("tb = " + tb);
        System.out.println("tb.equals(str) -> " + tb.equals(str));
        System.out.println("tb == str -> " + (tb == str)); // true only because both are interned constants
    }
}
