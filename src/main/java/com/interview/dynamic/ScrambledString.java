package com.interview.dynamic;

import java.util.HashMap;
import java.util.Map;

/**
 * Scramble string: a string can be split into two non empty parts at any point, the parts optionally
 * swapped, and the process repeated recursively on each part. Check if input2 is a scramble of input1.
 * <p>
 * Top down recursion memoized on the (range1, range2) pair: O(n^3) states, O(n) work each, so O(n^4) time.
 * <p>
 * Read question at https://leetcode.com/problems/scramble-string/
 */
public class ScrambledString {

    /**
     * Index for memoization.
     */
    private record Index(int start1, int end1, int start2, int end2) {
    }

    /**
     * Convenience entry point for whole strings.
     */
    public boolean isScrambled(String s1, String s2) {
        if (s1.length() != s2.length()) {
            return false;
        }
        if (s1.isEmpty()) {
            return true;
        }
        return isScrambled(s1.toCharArray(), s2.toCharArray(), 0, s1.length() - 1, 0, s2.length() - 1, new HashMap<>());
    }

    boolean isScrambled(char[] input1, char[] input2, int start1, int end1, int start2, int end2, Map<Index, Boolean> memMap) {

        //return false conditions
        if (start1 > end1 || start2 > end2) {
            return false;
        }
        if (end1 - start1 != end2 - start2) {
            return false;
        }

        Index index = new Index(start1, end1, start2, end2);

        //if we have already calculated value for index then lets use it instead of recalculating again.
        Boolean cached = memMap.get(index);
        if (cached != null) {
            return cached;
        }

        //if both input from their respective start to end are same then return true.
        boolean isSame = true;
        for (int i = start1, j = start2; i <= end1; i++, j++) {
            if (input1[i] != input2[j]) {
                isSame = false;
                break;
            }
        }

        if (isSame) {
            memMap.put(index, true);
            return true;
        }

        //check if both input from their respective start to end have same characters. If not then return false.
        Map<Character, Integer> countMap = new HashMap<>();
        for (int i = start1; i <= end1; i++) {
            countMap.merge(input1[i], 1, Integer::sum);
        }
        for (int i = start2; i <= end2; i++) {
            countMap.merge(input2[i], -1, Integer::sum);
        }

        //all values in map should have value 0 otherwise there is character mismatch. Return false in that case.
        boolean mismatch = countMap.values().stream().anyMatch(val -> val != 0);
        if (mismatch) {
            memMap.put(index, false);
            return false;
        }

        //for values from input range try splitting into 2 and check recursively if they match or not.
        for (int len = 0; len < end1 - start1; len++) {
            //e.g great gtear so match g ,g and reat, tear
            if (isScrambled(input1, input2, start1, start1 + len, start2, start2 + len, memMap) &&
                    isScrambled(input1, input2, start1 + len + 1, end1, start2 + len + 1, end2, memMap)) {
                memMap.put(index, true);
                return true;
            }
            //e.g great reatg so match g,g and reat,reat
            if (isScrambled(input1, input2, start1, start1 + len, end2 - len, end2, memMap) &&
                    isScrambled(input1, input2, start1 + len + 1, end1, start2, end2 - len - 1, memMap)) {
                memMap.put(index, true);
                return true;
            }
        }
        memMap.put(index, false);
        return false;
    }

    public static void main(String[] args) {
        ScrambledString ss = new ScrambledString();
        System.out.println(ss.isScrambled("great", "rgtae"));
        System.out.println(ss.isScrambled("abcde", "caebd"));
    }
}
