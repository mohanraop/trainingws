package com.interview.dynamic;

/**
 * Length of the longest even length subarray whose first half sums to the same as its second half.
 * <p>
 * Uses prefix sums (sum[i] = input[0] + ... + input[i-1]) so the sum of any range is O(1).
 * Time O(n^2), space O(n) (instead of the O(n^2) table of range sums).
 * <p>
 * http://www.geeksforgeeks.org/longest-even-length-substring-sum-first-second-half/
 * Test cases
 * Even length string
 * odd length string
 * 0 length string
 */
public class LongestEvenLengthSubstringOfEqualHalf {

    public int findMaxLength(int[] input) {
        int n = input.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + input[i];
        }

        //try longest lengths first so we can stop at the first match
        for (int len = n - n % 2; len >= 2; len -= 2) {
            int half = len / 2;
            for (int i = 0; i + len <= n; i++) {
                long firstHalf = prefix[i + half] - prefix[i];
                long secondHalf = prefix[i + len] - prefix[i + half];
                if (firstHalf == secondHalf) {
                    return len;
                }
            }
        }
        return 0;
    }

    public static void main(String[] args) {
        int[] input = {1, 5, 3, 8, 0, 2, 14, 9};
        LongestEvenLengthSubstringOfEqualHalf lel = new LongestEvenLengthSubstringOfEqualHalf();
        System.out.println(lel.findMaxLength(input));
    }
}
