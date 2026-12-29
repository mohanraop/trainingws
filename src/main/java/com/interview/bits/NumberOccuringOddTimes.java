package com.interview.bits;

/**
 * XOR of all elements cancels every number that appears an even number of times.
 * For two odd-occurring numbers a and b, any set bit of a ^ b splits the array into two groups that each
 * contain one of them. O(n) time, O(1) space.
 * http://www.geeksforgeeks.org/find-the-number-occurring-odd-number-of-times/
 * http://www.geeksforgeeks.org/find-two-non-repeating-elements-in-an-array-of-repeating-elements/
 */
public class NumberOccuringOddTimes {

    public int oneNumberOccuringOddTimes(int[] arr) {
        int r = 0;
        for (int num : arr) {
            r ^= num;
        }
        return r;
    }

    record Pair(int a, int b) {
    }

    public Pair twoNumbersOccuringOddTimes(int[] arr) {
        int xor = oneNumberOccuringOddTimes(arr);
        int lowestSetBit = xor & -xor;
        int r1 = 0;
        int r2 = 0;
        for (int num : arr) {
            if ((num & lowestSetBit) == 0) {
                r1 ^= num;
            } else {
                r2 ^= num;
            }
        }
        return new Pair(r1, r2);
    }

    public static void main(String[] args) {
        NumberOccuringOddTimes noot = new NumberOccuringOddTimes();
        int[] arr = {1, 2, 9, 9, 2, 1, 9, 7, 2, 1, 9, 1};
        Pair p = noot.twoNumbersOccuringOddTimes(arr);
        System.out.println(p.a() + " " + p.b());
    }
}
