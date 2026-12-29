package com.interview.recursion;

import java.util.HashMap;
import java.util.Map;

/**
 * Date 12/30/2015
 * @author mohan rao
 *
 * Given input array with every element in array having its pair element. How many minimum swaps needs to be
 * done so that all pair elements are adjacent to each other.
 *
 * At each pair position either bring the partner of the first element next to it, or the partner of the
 * second element next to the second one, and take the cheaper branch. An index map keeps swaps O(1).
 *
 * Time complexity is O(2^n)
 *
 * http://www.geeksforgeeks.org/minimum-number-of-swaps-required-for-arranging-pairs-adjacent-to-each-other/
 */
public class SetPairTogether {

    public int findMinimumSwaps(int[] input, Map<Integer, Integer> pair) {
        if (input.length % 2 != 0) {
            throw new IllegalArgumentException("Input must contain pairs");
        }
        Map<Integer, Integer> index = new HashMap<>();
        for (int i = 0; i < input.length; i++) {
            index.put(input[i], i);
        }
        return findMinimumSwapsUtil(input, pair, index, 0);
    }

    public int findMinimumSwapsUtil(int[] input, Map<Integer, Integer> pair, Map<Integer, Integer> index, int current) {
        if (current == input.length) {
            return 0;
        }

        int v1 = input[current];
        int v2 = input[current + 1];
        int pv2 = pair.get(v1);

        if (pv2 == v2) {
            return findMinimumSwapsUtil(input, pair, index, current + 2);
        } else {
            int idx1 = index.get(v1);
            int idx2 = index.get(v2);

            int idx3 = index.get(pair.get(v1));
            int idx4 = index.get(pair.get(v2));

            swap(index, input, idx2, idx3);
            int val1 = findMinimumSwapsUtil(input, pair, index, current + 2);
            swap(index, input, idx2, idx3);

            swap(index, input, idx1, idx4);
            int val2 = findMinimumSwapsUtil(input, pair, index, current + 2);
            swap(index, input, idx1, idx4);

            return 1 + Math.min(val1, val2);
        }
    }

    private void swap(Map<Integer, Integer> index, int[] input, int i, int j) {
        index.put(input[i], j);
        index.put(input[j], i);

        int t = input[i];
        input[i] = input[j];
        input[j] = t;
    }

    public static void main(String[] args) {
        SetPairTogether spt = new SetPairTogether();
        int[] input = {3, 5, 6, 4, 1, 2};
        Map<Integer, Integer> pair = Map.of(1, 3, 3, 1, 2, 6, 6, 2, 4, 5, 5, 4);
        System.out.println(spt.findMinimumSwaps(input, pair));
    }
}
