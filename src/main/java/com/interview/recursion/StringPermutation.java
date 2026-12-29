package com.interview.recursion;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Date 01/29/2016
 * @author mohan rao
 *
 * Generate all permutations of string in lexicographically sorted order where repetitions of
 * character is possible in string.
 *
 * Counting technique: iterate over the distinct characters in sorted order and pick each one while its count
 * is positive, which produces every distinct permutation exactly once and already in sorted order.
 * Time complexity O(n! * n) worst case, space complexity O(n).
 */
public class StringPermutation {

    public List<String> permute(char[] input) {
        Map<Character, Integer> countMap = new TreeMap<>();
        for (char ch : input) {
            countMap.merge(ch, 1, Integer::sum);
        }
        char[] str = new char[countMap.size()];
        int[] count = new int[countMap.size()];
        int index = 0;
        for (Map.Entry<Character, Integer> entry : countMap.entrySet()) {
            str[index] = entry.getKey();
            count[index] = entry.getValue();
            index++;
        }
        List<String> resultList = new ArrayList<>();
        char[] result = new char[input.length];
        permuteUtil(str, count, result, 0, resultList);
        return resultList;
    }

    public void permuteUtil(char[] str, int[] count, char[] result, int level, List<String> resultList) {
        if (level == result.length) {
            resultList.add(new String(result));
            return;
        }

        for(int i = 0; i < str.length; i++) {
            if(count[i] == 0) {
                continue;
            }
            result[level] = str[i];
            count[i]--;
            permuteUtil(str, count, result, level + 1, resultList);
            count[i]++;
        }
    }

    public static void main(String[] args) {
        StringPermutation sp = new StringPermutation();
        sp.permute("AABC".toCharArray()).forEach(System.out::println);
    }
}
