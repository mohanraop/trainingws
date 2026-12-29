package com.interview.string;

/**
 * Cycle leader iteration used by {@link InPlaceTransformationOfString}.
 * <p>
 * For a block of size {@code len = 3^k + 1}, the permutation that moves the element at even index {@code i} to
 * {@code i/2} and at odd index {@code i} to {@code len/2 + i/2} decomposes into cycles whose leaders are
 * 1, 3, 9, ..., 3^(k-1). Following each cycle once moves every element to its final position in O(len) time
 * and O(1) extra space.
 */
public class CycleLeaderIteration {

    /**
     * Permutes {@code str[start..end]} (both inclusive). The block size {@code end - start + 1} must be of the form 3^k + 1.
     */
    public void iterate(char[] str, int start, int end) {
        int len = end - start + 1;
        for (int power = 1; power < len; power *= 3) {
            int index = power;
            char carried = str[start + index];
            do {
                index = index % 2 == 0 ? index / 2 : len / 2 + index / 2;
                char displaced = str[start + index];
                str[start + index] = carried;
                carried = displaced;
            } while (index != power);
        }
    }

    public static void main(String[] args) {
        char[] str = "1a2b3c4d5e6f7g8h9iAjBkClDmEn".toCharArray(); // 28 = 3^3 + 1 characters
        new CycleLeaderIteration().iterate(str, 0, str.length - 1);
        System.out.println(new String(str));
    }
}
