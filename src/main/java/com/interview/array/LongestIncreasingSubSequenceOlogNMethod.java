package com.interview.array;

import java.util.Arrays;

/**
 * Date 08/01/2015
 * @author mohan rao
 *
 * Given an array, find longest (strictly) increasing subsequence in nlogn time complexity.
 *
 * T[i] holds the index of the smallest possible tail of an increasing subsequence of length i + 1. For every
 * element binary search T for the first tail &gt;= the element and replace it (or append if the element is larger
 * than all tails). R[i] remembers the predecessor of input[i] so the subsequence itself can be rebuilt.
 *
 * Time complexity O(n log n)
 * Space complexity O(n)
 *
 * References
 * http://www.geeksforgeeks.org/longest-monotonically-increasing-subsequence-size-n-log-n/
 * http://www.geeksforgeeks.org/construction-of-longest-monotonically-increasing-subsequence-n-log-n/
 */
public class LongestIncreasingSubSequenceOlogNMethod {

    /**
     * Returns the first index in T[0..len) whose value is &gt;= s (len if there is none).
     */
    private int ceilIndex(int[] input, int[] T, int len, int s) {
        int start = 0;
        int end = len;
        while (start < end) {
            int middle = (start + end) >>> 1;
            if (input[T[middle]] < s) {
                start = middle + 1;
            } else {
                end = middle;
            }
        }
        return start;
    }

    /**
     * Returns one longest increasing subsequence of the input.
     */
    public int[] findLongestIncreasingSubSequence(int[] input) {
        int[] T = new int[input.length];
        int[] R = new int[input.length];
        Arrays.fill(R, -1);
        int len = 0;
        for (int i = 0; i < input.length; i++) {
            int index = ceilIndex(input, T, len, input[i]);
            T[index] = i;
            if (index > 0) {
                R[i] = T[index - 1];
            }
            if (index == len) {
                len++;
            }
        }

        //walk predecessors back from the tail of the longest subsequence.
        int[] result = new int[len];
        int index = len == 0 ? -1 : T[len - 1];
        for (int k = len - 1; k >= 0; k--) {
            result[k] = input[index];
            index = R[index];
        }
        return result;
    }

    public int longestIncreasingSubSequence(int[] input) {
        return findLongestIncreasingSubSequence(input).length;
    }

    public static void main(String[] args) {
        int[] input = {3, 4, -1, 5, 8, 2, 3, 12, 7, 9, 10};
        LongestIncreasingSubSequenceOlogNMethod lis = new LongestIncreasingSubSequenceOlogNMethod();
        System.out.println("Longest increasing subsequence " + Arrays.toString(lis.findLongestIncreasingSubSequence(input)));
        System.out.println("Maximum length " + lis.longestIncreasingSubSequence(input));
    }
}
