package com.interview.dynamic;

/**
 * Date 09/23/2014
 * @author mohan rao
 *
 * Given an array of non negative numbers and a total, is there subset of numbers in this array which adds up
 * to given total. Another variation is given an array is it possible to split it up into 2 equal
 * sum partitions. Partition need not be equal sized. Just equal sum.
 *
 * T[i][j] is true if some subset of the first i numbers adds up to j.
 *
 * Time complexity - O(input.size * total_sum)
 * Space complexity - O(input.size*total_sum)
 *
 * Youtube video - https://youtu.be/s6FhG--P7z0
 */
public class SubsetSum {

    public boolean subsetSum(int[] input, int total) {
        if (total < 0) {
            return false;
        }
        boolean[][] T = new boolean[input.length + 1][total + 1];
        for (int i = 0; i <= input.length; i++) {
            T[i][0] = true;
        }

        for (int i = 1; i <= input.length; i++) {
            for (int j = 1; j <= total; j++) {
                //either skip input[i-1], or use it if it fits
                T[i][j] = T[i - 1][j] || (j >= input[i - 1] && T[i - 1][j - input[i - 1]]);
            }
        }
        return T[input.length][total];
    }

    /**
     * Equal sum partition is a subset sum problem with total = sum / 2.
     */
    public boolean partition(int[] arr) {
        long sum = 0;
        for (int value : arr) {
            sum += value;
        }
        if (sum % 2 != 0) {
            return false;
        }
        return subsetSum(arr, (int) (sum / 2));
    }

    public static void main(String[] args) {
        SubsetSum ss = new SubsetSum();
        int[] arr = {1, 3, 5, 5, 2, 1, 1, 6};
        System.out.println(ss.partition(arr));

        int[] arr1 = {2, 3, 7, 8};
        System.out.println(ss.subsetSum(arr1, 11));
    }
}
