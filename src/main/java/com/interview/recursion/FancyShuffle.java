package com.interview.recursion;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Date 07/05/2015
 * @author mohan rao
 *
 * Given an input with duplicate characters generate a shuffle which does not have
 * two duplicate characters together.
 *
 * Do regular permutation with repetition with additional constraint of keeping
 * duplicates away from each other. A branch is pruned as soon as the most frequent remaining character
 * can no longer be separated (its count exceeds (remaining + 1) / 2), which keeps the search from
 * exploring hopeless branches.
 *
 * Time complexity exponential in the worst case, space complexity O(n).
 */
public class FancyShuffle {

    /**
     * @return a shuffle with no two equal adjacent characters, or an empty array if none exists
     */
    public char[] shuffle(char[] input) {
        // map of character to its frequency
        Map<Character, Integer> map = new LinkedHashMap<>();
        for (char ch : input) {
            map.merge(ch, 1, Integer::sum);
        }
        char[] newInput = new char[map.size()];
        int[] freq = new int[map.size()];
        int index = 0;
        for (Map.Entry<Character, Integer> entry : map.entrySet()) {
            newInput[index] = entry.getKey();
            freq[index] = entry.getValue();
            index++;
        }
        char[] result = new char[input.length];
        return shuffleUtil(newInput, freq, result, 0, -1) ? result : new char[0];
    }

    // regular permutation code. If we find a permutation which satisfies the
    // constraint then return true and stop the process.
    private boolean shuffleUtil(char[] input, int[] freq, char[] result, int pos, int lastIndex) {
        if (pos == result.length) {
            return true;
        }
        int remaining = result.length - pos;
        for (int f : freq) {
            if (f > (remaining + 1) / 2) {
                return false;
            }
        }
        for (int i = 0; i < input.length; i++) {
            if (i == lastIndex || freq[i] == 0) {
                continue;
            }
            freq[i]--;
            result[pos] = input[i];
            if (shuffleUtil(input, freq, result, pos + 1, i)) {
                return true;
            }
            freq[i]++;
        }
        return false;
    }

    public static void main(String[] args) {
        FancyShuffle fs = new FancyShuffle();
        System.out.println(new String(fs.shuffle("bbcdaaaaa".toCharArray())));
        System.out.println("'" + new String(fs.shuffle("aaab".toCharArray())) + "' (no valid shuffle)");
    }
}
