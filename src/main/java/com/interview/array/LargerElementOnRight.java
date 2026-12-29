package com.interview.array;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Find next larger element on right side of a number in array for
 * all positions in array. Result holds the index of the next larger element, or -1 if none.
 *
 * Monotonic stack: indices whose next larger element is not yet known are kept on a stack with decreasing values;
 * each new element resolves every smaller element on top of the stack.
 *
 * This is different than finding largest element on right side which can
 * be done by keeping max while iterating from right
 * It is also different from find next higher number on right side which can
 * be found by keeping AVL tree and finding ceiling.
 *
 * Time complexity O(n)
 * Space complexity O(n)
 *
 * http://www.geeksforgeeks.org/next-greater-element/
 */
public class LargerElementOnRight {

    public int[] larger(int[] input) {
        Deque<Integer> stack = new ArrayDeque<>();
        int[] result = new int[input.length];
        Arrays.fill(result, -1);

        for (int i = 0; i < input.length; i++) {
            while (!stack.isEmpty() && input[stack.peek()] < input[i]) {
                result[stack.pop()] = i;
            }
            stack.push(i);
        }
        return result;
    }

    public static void main(String[] args) {
        LargerElementOnRight leo = new LargerElementOnRight();
        int[] input = {4, 2, -8, 6, 0, -3, -1, 1, 9};
        int[] result = leo.larger(input);
        StringBuilder output = new StringBuilder();
        for (int r : result) {
            output.append(r != -1 ? String.valueOf(input[r]) : "NIL").append(' ');
        }
        System.out.println(output);
    }
}
