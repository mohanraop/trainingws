package com.interview.misc;

/**
 * Sum of the Hamming distances over all pairs of equal length binary strings. For every bit position, each
 * (string with 0, string with 1) pair differs there, so it contributes count0s * count1s.
 * Time complexity O(n * length) instead of O(n^2 * length) for comparing every pair.
 * <p>
 * http://www.glassdoor.com/Interview/-a-first-write-a-function-to-calculate-the-hamming-distance-between-two-binary-numbers-b-write-a-function-that-takes-QTN_450885.htm
 * Test cases
 * Not equal length strings
 * String containing anything other than 0 and 1
 */
public class HammingDistanceBetweenPair {

    public long hammingDistance(String[] input){
        if (input.length == 0) {
            return 0;
        }
        int size = input[0].length();
        long total = 0;
        for(int i=0; i < size; i++){
            int count0s = 0;
            int count1s = 0;
            for(String str : input){
                if (str.length() != size) {
                    throw new IllegalArgumentException("All strings must have the same length");
                }
                switch (str.charAt(i)) {
                    case '0' -> count0s++;
                    case '1' -> count1s++;
                    default -> throw new IllegalArgumentException("Not a binary string: " + str);
                }
            }
            total += (long) count0s * count1s;
        }
        return total;
    }
    
    public static void main(String[] args){
        String[] input = {"10011","00011","11101","01010"};
        HammingDistanceBetweenPair hdb = new HammingDistanceBetweenPair();
        System.out.println(hdb.hammingDistance(input));
    }
}
