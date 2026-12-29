package com.interview.dynamic;

import java.util.HashMap;
import java.util.Map;

/**
 * A message containing letters from A-Z is being encoded to numbers using the following mapping:
 * 1 -> A
 * 2 -> B
 * 3 -> C
 * 26-> Z
 * Given an encoded message containing digits, determine the total number of ways to decode it.
 *
 * Top down memoized DP: time O(n), space O(n).
 *
 * https://leetcode.com/problems/decode-ways/
 */
public class DecodeWays {

    public int numDecodings(String s) {
        if (s.isEmpty()) {
            return 0;
        }
        Map<Integer, Integer> count = new HashMap<>();
        return numDecodingsUtil(s, 0, count);
    }

    public int numDecodingsUtil(String s, int start, Map<Integer, Integer> count) {
        if (s.length() == start) {
            return 1;
        }
        Integer cached = count.get(start);
        if (cached != null) {
            return cached;
        }
        //a code can never start with 0
        if (s.charAt(start) == '0') {
            count.put(start, 0);
            return 0;
        }
        //decode one digit
        int ways = numDecodingsUtil(s, start + 1, count);

        //decode two digits if they form a number <= 26 (10..26 since first digit is not 0)
        if (start < s.length() - 1) {
            int twoDigits = (s.charAt(start) - '0') * 10 + (s.charAt(start + 1) - '0');
            if (twoDigits <= 26) {
                ways += numDecodingsUtil(s, start + 2, count);
            }
        }
        count.put(start, ways);
        return ways;
    }

    public static void main(String[] args) {
        DecodeWays decodeWays = new DecodeWays();
        System.out.println(decodeWays.numDecodings("226"));
        System.out.println(decodeWays.numDecodings("20320"));
    }
}
