package com.interview.string;

import java.util.ArrayList;
import java.util.List;

/**
 * Date 04/06/2016
 * @author mohan rao
 *
 * Design an algorithm to encode a list of strings to a string. The encoded string is then sent over the network
 * and is decoded back to the original list of strings.
 * <p>
 * Each string is prefixed with its length written as 4 characters holding one byte each (little endian),
 * so any character, including delimiters, may appear in the strings.
 * <p>
 * Time complexity O(total length) for both encode and decode.
 *
 * Reference
 * https://leetcode.com/problems/encode-and-decode-strings/
 */
public class StringEncoderDecoder {

    private static final int HEADER_LENGTH = 4;

    // Encodes a list of strings to a single string.
    public String encode(List<String> strs) {
        StringBuilder buff = new StringBuilder();
        for (String str : strs) {
            appendFixedLength(buff, str.length());
            buff.append(str);
        }
        return buff.toString();
    }

    private void appendFixedLength(StringBuilder buff, int len) {
        for (int i = 0; i < HEADER_LENGTH; i++) {
            buff.append((char) (len & 0xFF));
            len >>>= 8;
        }
    }

    private int toSize(String str, int offset) {
        int val = 0;
        for (int i = HEADER_LENGTH - 1; i >= 0; i--) {
            val = (val << 8) | (str.charAt(offset + i) & 0xFF);
        }
        return val;
    }

    // Decodes a single string to a list of strings.
    public List<String> decode(String s) {
        List<String> result = new ArrayList<>();
        int index = 0;
        while (index < s.length()) {
            int size = toSize(s, index);
            index += HEADER_LENGTH;
            result.add(s.substring(index, index + size));
            index += size;
        }
        return result;
    }
}
