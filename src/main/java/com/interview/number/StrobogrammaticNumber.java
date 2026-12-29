package com.interview.number;

/**
 * A strobogrammatic number is a number that looks the same when rotated 180 degrees (looked at upside down).
 * Compare digits from both ends: each pair must be one of 0-0, 1-1, 8-8, 6-9 or 9-6.
 * <p>
 * Time complexity O(n), space complexity O(1).
 * <p>
 * https://leetcode.com/problems/strobogrammatic-number/
 */
public class StrobogrammaticNumber {
    public boolean isStrobogrammatic(String num) {
        for (int i = 0, j = num.length() - 1; i <= j; i++, j--) {
            if (rotated(num.charAt(i)) != num.charAt(j)) {
                return false;
            }
        }
        return true;
    }

    private int rotated(char ch) {
        return switch (ch) {
            case '0', '1', '8' -> ch;
            case '6' -> '9';
            case '9' -> '6';
            default -> -1; // cannot be rotated
        };
    }
}
