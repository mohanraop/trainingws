package com.interview.dynamic;

/**
 * Maximum number of 'A's that can be printed with n key presses using the keys
 * A, Ctrl-A, Ctrl-C and Ctrl-V.
 * <p>
 * For n >= 7 the best sequence ends with Ctrl-A, Ctrl-C followed by some Ctrl-Vs. If the breakpoint
 * (last plain keystroke before Ctrl-A) is b, the result is T[b] * (n - b - 1).
 * <p>
 * DP: time O(n^2), space O(n). The recursive version is exponential.
 * <p>
 * http://www.geeksforgeeks.org/how-to-print-maximum-number-of-a-using-given-four-keys/
 * Test cases
 * Negative number
 * Number less than 7
 * Number greater than equal to 7
 */
public class CountAs {

    public int countAsRec(int n) {
        if (n < 7) {
            return Math.max(n, 0);
        }
        int max = 0;
        for (int b = n - 3; b > 0; b--) {
            max = Math.max(max, (n - b - 1) * countAsRec(b));
        }
        return max;
    }

    public int countAs(int n) {
        if (n < 7) {
            return Math.max(n, 0);
        }

        int[] T = new int[n + 1];
        for (int i = 1; i < 7; i++) {
            T[i] = i;
        }
        for (int i = 7; i <= n; i++) {
            for (int b = i - 3; b > 0; b--) {
                T[i] = Math.max(T[i], T[b] * (i - b - 1));
            }
        }
        return T[n];
    }

    public static void main(String[] args) {
        CountAs ca = new CountAs();
        System.out.println(ca.countAsRec(25));
        System.out.println(ca.countAs(25));
    }
}
