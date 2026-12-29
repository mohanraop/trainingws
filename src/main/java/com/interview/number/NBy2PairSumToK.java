package com.interview.number;

/**
 * Write a program to determine whether n/2 distinctive pairs can be formed 
 * from given n integers where n is even and each pair's sum is divisible by given k. 
 * Numbers cannot be repeated in the pairs, that means only you can form total n/2 pairs.
 */
public class NBy2PairSumToK {

    /**
     * Count numbers by remainder mod k: remainder r must pair with remainder k - r, so their counts must be
     * equal, and remainders 0 and k/2 must occur an even number of times. Time O(n + k), space O(k).
     */
    public boolean pair(int[] input,int k){
        if (input.length % 2 != 0) {
            return false;
        }
        int[] count = new int[k];
        for (int value : input) {
            count[Math.floorMod(value, k)]++; // floorMod keeps the remainder non-negative for negative values
        }

        if(count[0]%2 != 0){
            return false;
        }
        if(k%2==0){
            if(count[k/2]%2 != 0){
                return false;
            }
        }
        for(int i=1; i < k - i; i++){
            if(count[i] != count[k-i]){
                return false;
            }
        }
        return true;
    }
    
    public static void main(String[] args){
        int[] input = {5,7,6,8,2,6,10,4};
        NBy2PairSumToK nb = new NBy2PairSumToK();
        System.out.println(nb.pair(input, 6));
    }
}
