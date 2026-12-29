package com.interview.number;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.List;
import java.util.Queue;

/**
 * Given an array of digits, find the largest number that can be made from some of them and is a multiple of 3.
 * <p>
 * Sort the digits and distribute them into three queues by remainder mod 3 (each queue stays sorted ascending).
 * If the digit sum has remainder 1, drop the smallest digit with remainder 1, or else the two smallest with
 * remainder 2 (and symmetrically for remainder 2). The remaining digits sorted descending form the answer.
 * <p>
 * Time complexity O(n log n), space complexity O(n).
 * <p>
 * http://www.geeksforgeeks.org/find-the-largest-number-multiple-of-3/
 */
public class LargestMultipleOf3inArray {

    public void swap(int[] input, int i, int j) {
        int temp = input[i];
        input[i] = input[j];
        input[j] = temp;
    }

    private void reverse(int[] input) {
        for (int i = 0; i < input.length / 2; i++) {
            swap(input, i, input.length - 1 - i);
        }
    }

    /**
     * Returns the digits of the answer, most significant first, or null if no non-empty answer exists.
     * The input array is sorted as a side effect.
     */
    public int[] largestMultiple(int[] input) {
        Arrays.sort(input);
        List<Queue<Integer>> queues = List.of(new ArrayDeque<>(), new ArrayDeque<>(), new ArrayDeque<>());
        int sum = 0;
        for (int digit : input) {
            queues.get(digit % 3).add(digit);
            sum += digit;
        }
        int remainder = sum % 3;
        if (remainder != 0) {
            Queue<Integer> same = queues.get(remainder);
            Queue<Integer> other = queues.get(3 - remainder);
            if (!same.isEmpty()) {
                same.poll();
            } else if (other.size() >= 2) {
                other.poll();
                other.poll();
            } else {
                return null;
            }
        }
        int[] output = queues.stream().flatMap(Queue::stream).mapToInt(Integer::intValue).toArray();
        Arrays.sort(output);
        reverse(output);
        return output;
    }

    public static void main(String[] args) {
        int[] input = {8, 9, 0, 2, 2, 2};
        LargestMultipleOf3inArray lma = new LargestMultipleOf3inArray();
        System.out.println(Arrays.toString(lma.largestMultiple(input)));
    }
}
