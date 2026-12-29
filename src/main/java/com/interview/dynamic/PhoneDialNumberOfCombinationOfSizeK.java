package com.interview.dynamic;

import java.util.HashMap;
import java.util.Map;

/**
 * Given the mobile numeric keypad. You can only press buttons that are
 * up,left,right or down to the current button (or the same button again). You are not allowed to press
 * bottom row corner buttons (i.e. * and # ).Given a N find out the number of
 * numbers possible of given length.
 *
 * The idea is that to calculate for i all you have to do is add up i-1 values of all the neighbors.
 * e.g for i =2 and at 0 you need find i=1s of all neighbors including 0 and add them up.
 *
 * Time O(k * keys), space O(keys).
 */
public class PhoneDialNumberOfCombinationOfSizeK {

    private static final int[][] NEIGHBOURS = {{-1, 0}, {0, -1}, {0, 0}, {0, 1}, {1, 0}};

    /**
     * -1 in the input means don't use that position
     *
     * @param k     length of the numbers to count
     * @param input keypad layout
     * @return how many numbers of length k can be dialled
     */
    public int numberOfCombination(int k, int[][] input) {
        if (input == null || input.length == 0) {
            throw new IllegalArgumentException("keypad must not be empty");
        }
        if (k <= 0) {
            return 0;
        }
        //previous.get(key) = how many numbers of the current length end at key
        Map<Integer, Integer> previous = new HashMap<>();

        for (int[] row : input) {
            for (int key : row) {
                if (key >= 0) {
                    previous.put(key, 1);
                }
            }
        }

        for (int x = 1; x < k; x++) {
            Map<Integer, Integer> current = new HashMap<>();
            for (int i = 0; i < input.length; i++) {
                for (int j = 0; j < input[i].length; j++) {
                    if (input[i][j] < 0) {
                        continue;
                    }
                    for (int[] d : NEIGHBOURS) {
                        int ni = i + d[0];
                        int nj = j + d[1];
                        if (ni < 0 || ni >= input.length || nj < 0 || nj >= input[ni].length || input[ni][nj] < 0) {
                            continue;
                        }
                        current.merge(input[i][j], previous.get(input[ni][nj]), Integer::sum);
                    }
                }
            }
            previous = current;
        }
        int count = 0;
        for (int c : previous.values()) {
            count += c;
        }
        return count;
    }

    public static void main(String[] args) {
        int[][] input = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}, {-1, 0, -1}};
        PhoneDialNumberOfCombinationOfSizeK pdn = new PhoneDialNumberOfCombinationOfSizeK();
        System.out.println(pdn.numberOfCombination(3, input));
    }
}
