package com.interview.number;

import java.util.Arrays;

/**
 * Given a number as an array of digits, find the smallest palindrome strictly larger than it.
 * <p>
 * Compare the left half with the mirrored right half from the middle outwards. If the left side is larger
 * at the first difference, mirroring the left half onto the right is enough. Otherwise (left smaller, or the
 * number is already a palindrome) add one to the middle of the left half, propagate the carry leftwards and
 * mirror. All 9s (e.g. 999) is the special case whose answer has one more digit (1001).
 * <p>
 * Time complexity O(n), space complexity O(1) (O(n) only for the all-9s case).
 * <p>
 * http://www.geeksforgeeks.org/given-a-number-find-next-smallest-palindrome-larger-than-this-number/
 */
public class NextLargestPalindrome {

    /**
     * Updates num in place to the next larger palindrome and returns it. If num consists only of 9s the answer
     * needs one more digit, so a new array is returned and num is left unchanged.
     */
    public int[] nextPalindrome(int[] num) {
        if (num.length == 0) {
            return num;
        }
        if (Arrays.stream(num).allMatch(d -> d == 9)) {
            int[] result = new int[num.length + 1];
            result[0] = 1;
            result[num.length] = 1;
            return result;
        }

        int mid = num.length / 2;
        int i = mid - 1;
        int j = num.length % 2 == 0 ? mid : mid + 1;

        while (i >= 0 && num[i] == num[j]) {
            i--;
            j++;
        }

        boolean leftSmaller = i < 0 || num[i] < num[j];

        if (!leftSmaller) {
            while (i >= 0) {
                num[j++] = num[i--];
            }
        } else {
            int carry;
            if (num.length % 2 != 0) {
                num[mid] = num[mid] + 1;
                carry = num[mid] / 10;
                num[mid] = num[mid] % 10;
                j = mid + 1;
            } else {
                j = mid;
                carry = 1;
            }
            i = mid - 1;
            while (i >= 0) {
                num[i] = carry + num[i];
                carry = num[i] / 10;
                num[i] = num[i] % 10;
                num[j++] = num[i--];
            }
        }
        return num;
    }

    public void printArray(int[] num) {
        System.out.println(Arrays.toString(num));
    }

    public static void main(String[] args) {
        NextLargestPalindrome nextLargestPalindrome = new NextLargestPalindrome();
        nextLargestPalindrome.printArray(nextLargestPalindrome.nextPalindrome(new int[]{6, 5, 4, 4, 5, 6}));
        nextLargestPalindrome.printArray(nextLargestPalindrome.nextPalindrome(new int[]{1, 2, 9, 3}));
        nextLargestPalindrome.printArray(nextLargestPalindrome.nextPalindrome(new int[]{9, 9, 9}));
    }
}
