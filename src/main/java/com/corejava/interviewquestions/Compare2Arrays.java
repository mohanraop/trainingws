package com.corejava.interviewquestions;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/** Checks whether two arrays contain the same elements with the same multiplicities, in any order. */
public class Compare2Arrays {
    public static void main(String[] args) {
        System.out.println(check(new int[]{12, 12, 12, 12}, new int[]{12, 12, 12, 12}, 4)); // true
        System.out.println(check(new int[]{12, 1, 2, 21}, new int[]{2, 1, 1, 12}, 4));      // false
        System.out.println(check2(new long[]{1, 2, 5, 4, 0}, new long[]{2, 4, 5, 0, 1}, 5)); // true
    }

    /** Frequency-map approach: O(N) time, O(N) space. */
    public static boolean check2(long[] a, long[] b, int n) {
        Map<Long, Integer> freq = new HashMap<>();
        for (int i = 0; i < n; i++) {
            freq.merge(a[i], 1, Integer::sum);
        }
        for (int i = 0; i < n; i++) {
            Integer count = freq.get(b[i]);
            if (count == null) {
                return false; // b has an element a does not (or has it more often)
            }
            if (count == 1) {
                freq.remove(b[i]);
            } else {
                freq.put(b[i], count - 1);
            }
        }
        return freq.isEmpty();
    }

    /** Sorting approach: O(N log N) time; sorts copies so the caller's arrays are left untouched. */
    public static boolean check(int[] a, int[] b, int n) {
        int[] sa = Arrays.copyOf(a, n);
        int[] sb = Arrays.copyOf(b, n);
        Arrays.sort(sa);
        Arrays.sort(sb);
        return Arrays.equals(sa, sb);
    }
}
