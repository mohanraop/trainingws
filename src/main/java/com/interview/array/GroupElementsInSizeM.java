package com.interview.array;

import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

/**
 * This answers two questions.
 * Group elements in size m such that in every group only unique elements are possible.
 * It also answers question where rearrange array such that same elements are at least m
 * distance from each other.
 *
 * Count every element, then place elements in decreasing order of frequency at positions
 * 0, m, 2m, ..., then 1, 1+m, 1+2m, ... and so on. Arrangement is impossible if some element occurs more
 * than ceil(n/m) times.
 *
 * Time complexity O(n + d log d) where d is the number of distinct elements
 * Space complexity O(d)
 *
 * http://www.careercup.com/question?id=6026101998485504
 */
public class GroupElementsInSizeM {

    private record Pair(int num, int count) {
    }

    public boolean group(int[] input, int m) {
        if (m < 1) {
            throw new IllegalArgumentException("m must be positive");
        }
        Map<Integer, Integer> count = new HashMap<>();
        for (int i : input) {
            count.merge(i, 1, Integer::sum);
        }

        int maxAllowed = (input.length + m - 1) / m;
        PriorityQueue<Pair> maxHeap = new PriorityQueue<>(Math.max(1, count.size()),
                Comparator.comparingInt(Pair::count).reversed());
        for (Map.Entry<Integer, Integer> entry : count.entrySet()) {
            //if any count is greater than ceil(len/m) then this arrangement is not possible
            if (entry.getValue() > maxAllowed) {
                return false;
            }
            maxHeap.offer(new Pair(entry.getKey(), entry.getValue()));
        }
        int current = 0;
        int position = current;
        while (!maxHeap.isEmpty()) {
            Pair p = maxHeap.poll();
            for (int i = 0; i < p.count(); i++) {
                input[position] = p.num();
                position += m;
                if (position >= input.length) {
                    current++;
                    position = current;
                }
            }
        }
        return true;
    }

    public static void main(String[] args) {
        GroupElementsInSizeM gps = new GroupElementsInSizeM();
        int[] input = {2, 1, 5, 1, 3, 5, 3, 3, 4};
        System.out.println(gps.group(input, 3));
        System.out.println(Arrays.toString(input));

        //8 occurs 4 times but there are only ceil(8/3) = 3 groups, so this is impossible.
        int[] input1 = {1, 2, 3, 8, 8, 8, 7, 8};
        System.out.println(gps.group(input1, 3));
    }
}
