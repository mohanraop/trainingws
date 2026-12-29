package com.interview.bits;

class Pair {
    int x;
    int y;
}

/**
 * XOR tricks over 1..n, O(n) time and O(1) space:
 * xor of the array and of 1..n leaves a ^ b for the two numbers we want; any set bit of a ^ b splits
 * all values into two groups, each containing exactly one of them.
 *
 * http://www.geeksforgeeks.org/find-the-two-repeating-elements-in-a-given-array/
 * http://www.geeksforgeeks.org/find-a-repeating-and-a-missing-number/
 */
public class MissingNumbers {

    /**
     * arr holds 1..n with one number missing and one number repeated.
     * @return pair with x = missing number, y = repeated number
     */
    public Pair findMissingAndRepeated(int[] arr, int n) {
        Pair p = splitByXor(arr, n);
        // xor alone cannot tell which is which; the repeated one is present in the array
        for (int num : arr) {
            if (num == p.x) {
                int t = p.x;
                p.x = p.y;
                p.y = t;
                break;
            }
        }
        return p;
    }

    /**
     * arr holds 1..n with two numbers missing.
     * @return pair with the two missing numbers
     */
    public Pair findTwoMissingNumber(int[] arr, int n) {
        return splitByXor(arr, n);
    }

    private Pair splitByXor(int[] arr, int n) {
        int xor = 0;
        for (int num : arr) {
            xor ^= num;
        }
        for (int i = 1; i <= n; i++) {
            xor ^= i;
        }
        int lowestSetBit = xor & -xor;
        int set1 = 0;
        int set2 = 0;
        for (int num : arr) {
            if ((num & lowestSetBit) != 0) {
                set1 ^= num;
            } else {
                set2 ^= num;
            }
        }
        for (int i = 1; i <= n; i++) {
            if ((i & lowestSetBit) != 0) {
                set1 ^= i;
            } else {
                set2 ^= i;
            }
        }
        Pair p = new Pair();
        p.x = set1;
        p.y = set2;
        return p;
    }

    public static void main(String[] args) {
        MissingNumbers mn = new MissingNumbers();
        Pair p = mn.findMissingAndRepeated(new int[]{1, 2, 3, 5, 5}, 5);
        System.out.println("missing " + p.x + ", repeated " + p.y);
        p = mn.findTwoMissingNumber(new int[]{1, 5, 3, 6}, 6);
        System.out.println("missing " + p.x + " and " + p.y);
    }
}
