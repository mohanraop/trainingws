package com.interview.dynamic;

/**
 * Finding the number of ways a given score could be reached for a game with 3 different ways of scoring (e.g. 3, 5 and 10 points).
 * Both versions are O(total * score.length) time and O(total) space.
 *
 * test case
 * what happens if total can't be formed with given values (result is 0)
 * what if numbers are 0 or negative (rejected with IllegalArgumentException)
 */
public class NumberOfWaysToScorePoints {

    //in this version to make 3 - 1,2 is same as 2,1.
    //This is similar to coin changing problem
    public int version1(int[] score, int total) {
        validate(score);
        int[] T = new int[total + 1];
        T[0] = 1;
        for (int s : score) {
            for (int j = s; j <= total; j++) {
                T[j] += T[j - s];
            }
        }
        return T[total];
    }

    //in this version to make 3 - 1,2 and 2,1 are counted different.
    //This is same as fibo series only that fibo series looks at last 2 numbers and here we look back k values
    public int version2(int[] score, int total) {
        validate(score);
        int[] T = new int[total + 1];
        T[0] = 1;
        for (int i = 1; i <= total; i++) {
            for (int s : score) {
                if (s <= i) {
                    T[i] += T[i - s];
                }
            }
        }
        return T[total];
    }

    private static void validate(int[] score) {
        for (int s : score) {
            if (s <= 0) {
                throw new IllegalArgumentException("scores must be positive: " + s);
            }
        }
    }

    public static void main(String[] args) {
        int[] score = {1, 2, 3};
        NumberOfWaysToScorePoints now = new NumberOfWaysToScorePoints();
        System.out.println(now.version1(score, 4));
        System.out.println(now.version2(score, 4));
    }
}
