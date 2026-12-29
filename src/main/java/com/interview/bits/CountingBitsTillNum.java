package com.interview.bits;

/**
 * Date 04/03/2016
 * @author mohan rao
 *
 * Given a non negative integer number num. For every numbers i in the range 0 ≤ i ≤ num calculate
 * the number of 1's in their binary representation and return them as an array.
 *
 * Time complexity O(n)
 * Space complexity O(n)
 *
 * https://leetcode.com/problems/counting-bits/
 */
public class CountingBitsTillNum {
    public int[] countBits(int num) {
        if (num < 0) {
            throw new IllegalArgumentException("num must be non negative: " + num);
        }
        int[] count = new int[num + 1];
        // i has the bits of i/2 plus its own lowest bit
        for (int i = 1; i <= num; i++) {
            count[i] = count[i >> 1] + (i & 1);
        }
        return count;
    }
}
