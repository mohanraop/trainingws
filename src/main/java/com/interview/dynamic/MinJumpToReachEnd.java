package com.interview.dynamic;

import java.util.ArrayDeque;
import java.util.Arrays;
import java.util.Deque;

/**
 * Date 06/12/2014
 * @author tusrao
 *
 * Given an array of non negative integers where each element represents the max
 * number of steps that can be made forward from that element. Write a function to
 * return the minimum number of jumps to reach the end of the array from first element
 *
 * Solution
 * Have 2 for loop. j trails i. If arr[j] + j >= i then you calculate new jump
 * and result.
 *
 * Space complexity O(n) to maintain result and min jumps
 * Time complexity O(n^2). The greedy {@link #jump(int[])} is O(n).
 *
 * Reference
 * http://www.geeksforgeeks.org/minimum-number-of-jumps-to-reach-end-of-a-given-array/
 */
public class MinJumpToReachEnd {

    /**
     * DP version. result[i] is filled with the index we jump to i from.
     * Returns Integer.MAX_VALUE - 1 if the end cannot be reached.
     */
    public int minJump(int[] arr, int[] result) {
        if (arr.length == 0) {
            return 0;
        }
        int[] jump = new int[arr.length];
        Arrays.fill(jump, 1, jump.length, Integer.MAX_VALUE - 1);

        for (int i = 1; i < arr.length; i++) {
            for (int j = 0; j < i; j++) {
                if (arr[j] + j >= i && jump[i] > jump[j] + 1) {
                    result[i] = j;
                    jump[i] = jump[j] + 1;
                }
            }
        }

        return jump[jump.length - 1];
    }

    /**
     * Greedy version: from position i jump to the reachable index that lets us reach farthest next.
     * Returns -1 if the end cannot be reached.
     * https://leetcode.com/problems/jump-game-ii/
     */
    public int jump(int[] nums) {
        if (nums.length <= 1) {
            return 0;
        }
        int count = 0;
        int i = 0;
        while (i + nums[i] < nums.length - 1) {
            int maxVal = 0;
            int maxValIndex = -1;
            for (int j = 1; j <= nums[i]; j++) {
                if (nums[j + i] + j > maxVal) {
                    maxVal = nums[j + i] + j;
                    maxValIndex = i + j;
                }
            }
            //no reachable index takes us any further, so the end is unreachable
            if (maxValIndex == -1 || maxValIndex + nums[maxValIndex] <= i + nums[i]) {
                return -1;
            }
            i = maxValIndex;
            count++;
        }
        return count + 1;
    }

    public static void main(String[] args) {
        MinJumpToReachEnd mj = new MinJumpToReachEnd();
        int[] arr = {1, 3, 5, 3, 2, 2, 6, 1, 6, 8, 9};
        int[] r = new int[arr.length];
        System.out.println(mj.minJump(arr, r));

        //print the path by walking back through result[]
        Deque<Integer> path = new ArrayDeque<>();
        for (int i = arr.length - 1; i != 0; i = r[i]) {
            path.addFirst(i);
        }
        path.addFirst(0);
        System.out.println("Path (indices): " + path);

        System.out.println(mj.jump(arr));
        System.out.println(mj.jump(new int[]{2, 3, 1, 1, 4}));
        System.out.println(mj.jump(new int[]{3, 2, 1, 0, 4}));
    }
}
