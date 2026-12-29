package com.interview.array;

/**
 * Every child gets at least one candy and a child with a higher rating than a neighbour gets more candies than
 * that neighbour. Find the minimum number of candies.
 *
 * Single pass with O(1) space: increasing runs get 1, 2, 3, ... candies; for a decreasing run every new child
 * effectively adds one candy to each child of the run so far (diff), and the peak is bumped only when the
 * decreasing run becomes as long as the increasing run before it.
 *
 * Time complexity O(n)
 * Space complexity O(1)
 *
 * References
 * https://leetcode.com/problems/candy/
 */
public class LeetCodeCandy {
    public int candy(int[] ratings) {
        if (ratings.length == 0) {
            return 0;
        }
        int pointOfChange = 0;
        int totalCandies = 1;
        int currentCandy = 1;
        boolean isIndependent = true;
        int maxHeight = 0;
        for (int i = 1; i < ratings.length; i++) {
            int diff = 0;
            if (ratings[i] > ratings[i-1]) {
                currentCandy += 1;
            } else if (ratings[i] == ratings[i-1]) {
                isIndependent = true;
                pointOfChange = i;
                currentCandy = 1;
            } else {
                if (currentCandy == 1) {
                    if (!isIndependent) {
                        if (i - pointOfChange == maxHeight - 1) {
                            pointOfChange--;
                        }
                    }
                }
                else {
                    maxHeight = currentCandy;
                    currentCandy = 1;
                    isIndependent = false;
                    pointOfChange = i;
                }
                diff = i - pointOfChange;
            }
            totalCandies += (diff + currentCandy);
        }
        return totalCandies;
    }

    public static void main(String[] args) {
        LeetCodeCandy leetCodeCandy = new LeetCodeCandy();
        System.out.println(leetCodeCandy.candy(new int[]{1, 0, 2}));
        System.out.println(leetCodeCandy.candy(new int[]{1, 3, 4, 5, 2}));
    }
}
