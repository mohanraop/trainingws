package com.interview.bits;

/**
 * http://www.careercup.com/question?id=5399897561890816
 * Idea is simple. Count the number of times it takes to swap 0s such that all
 * 1's are at least significant position.
 * e.g 1010 -> 1001 -> 101 -> 11
 *     1010  -> 110 -> 101 -> 11
 *
 * No matter which route you take it leads to same result so just looking at swaps you can say
 * which player will win. Every 0 must be moved past every 1 that is more significant than it, so the
 * number of moves is the sum, over the 0 bits, of the 1s above them. O(number of bits).
 */
public class WinnerWithBeautifulNumber {

    public int winner(int n) {
        int onesSeen = 0;
        int moves = 0;
        // start from the highest set bit; doubling up to it would overflow for n >= 2^30
        for (int i = Integer.highestOneBit(n); i > 0; i >>>= 1) {
            if ((n & i) != 0) {
                onesSeen++;
            } else {
                moves += onesSeen;
            }
        }
        return moves % 2 == 0 ? 2 : 1;
    }

    public static void main(String[] args) {
        WinnerWithBeautifulNumber wwb = new WinnerWithBeautifulNumber();
        System.out.println(wwb.winner(37));
        System.out.println(wwb.winner(10));
        System.out.println(wwb.winner(1 << 30));
    }
}
