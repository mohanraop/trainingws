package com.interview.string;

/**
 * Transform "a1b2c3d4..." into "abcd...1234..." in place.
 * <p>
 * The array is split into blocks of size 3^k + 1 (largest first); each block is permuted with the cycle leader
 * iteration, then neighbouring blocks are merged by rotating (three reversals) the second half of the processed
 * prefix with the first half of the next block.
 * <p>
 * Time complexity O(n log n), space complexity O(1). The input length must be even.
 * <p>
 * http://www.geeksforgeeks.org/an-in-place-algorithm-for-string-transformation/
 */
public class InPlaceTransformationOfString {

    private void reverse(char[] str, int low, int high) {
        while (low < high) {
            char temp = str[low];
            str[low++] = str[high];
            str[high--] = temp;
        }
    }

    /**
     * Cycle leader iteration on {@code str[start..end]} (inclusive); block size must be 3^k + 1.
     */
    public void cycleLeaderIteration(char[] str, int start, int end) {
        new CycleLeaderIteration().iterate(str, start, end);
    }

    public void inPlaceTransformationImproved(char[] str) {
        if (str.length % 2 != 0) {
            throw new IllegalArgumentException("Input length must be even");
        }
        int low = 0;
        int size = str.length;
        while (size > 0) {
            int blockSize = get3PowerK1(size);
            cycleLeaderIteration(str, low, low + blockSize - 1);
            size -= blockSize;
            low += blockSize;
        }
        int end = get3PowerK1(str.length);
        while (end < str.length) {
            int nextEnd = get3PowerK1(str.length - end);
            // rotate [digits of the prefix][letters of the next block] into [letters][digits]
            reverse(str, end / 2, end - 1);
            reverse(str, end / 2, end + nextEnd / 2 - 1);
            reverse(str, end / 2, end / 2 + nextEnd / 2 - 1);
            end += nextEnd;
        }
    }

    /**
     * Returns the largest value of the form 3^k + 1 that is not greater than {@code size} (at least 2).
     */
    private int get3PowerK1(int size) {
        int power = 1;
        while (power * 3 + 1 <= size) {
            power *= 3;
        }
        return power + 1;
    }

    public static void main(String[] args) {
        char[] str = "a1b2c3d4e5f6g7h8i9jAkBlCmD".toCharArray();
        new InPlaceTransformationOfString().inPlaceTransformationImproved(str);
        System.out.println(new String(str));
    }
}
