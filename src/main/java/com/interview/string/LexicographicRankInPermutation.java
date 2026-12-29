package com.interview.string;

/**
 * Find the 1-based lexicographic rank of a string among all permutations of its characters.
 * All characters are assumed to be distinct.
 * <p>
 * rank = 1 + sum over i of (number of smaller characters to the right of i) * (n - i - 1)!
 * <p>
 * Time complexity O(n^2) (an order-statistic tree would make counting O(log n)), space complexity O(1).
 * The result must fit in an int, which limits inputs to roughly 12 characters.
 */
public class LexicographicRankInPermutation {

    private int findNumberOfSmallerCharactersOnRight(int index, char[] str) {
        int count = 0;
        for (int i = index + 1; i < str.length; i++) {
            if (str[i] < str[index]) {
                count++;
            }
        }
        return count;
    }

    public int rank(char[] str) {
        long rank = 0;
        long factorial = 1; // (n - i - 1)!, built up from the right
        for (int i = str.length - 1; i >= 0; i--) {
            rank += factorial * findNumberOfSmallerCharactersOnRight(i, str);
            factorial *= str.length - i;
        }
        return Math.toIntExact(rank + 1);
    }

    public static void main(String[] args) {
        LexicographicRankInPermutation lrp = new LexicographicRankInPermutation();
        System.out.println(lrp.rank("STRING".toCharArray())); // 598
    }
}
