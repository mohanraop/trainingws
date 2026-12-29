package com.interview.misc;

import java.util.ArrayList;
import java.util.List;

/**
 * Return the kth (1-based) permutation of [1..n] in lexicographic order.
 * <p>
 * With m numbers left there are (m-1)! permutations starting with each of them, so the next number is the
 * ceil(k / (m-1)!)th unused one; subtract the skipped blocks from k and repeat.
 * <p>
 * Time complexity O(n^2) (list removals), space complexity O(n). n! must fit in an int (n <= 12).
 * <p>
 * https://leetcode.com/problems/permutation-sequence/
 */
public class GetKthPermutation {

    public String getPermutation(int n, int k) {
        List<Integer> unused = new ArrayList<>();
        for (int i = 1; i <= n; i++) {
            unused.add(i);
        }
        StringBuilder result = new StringBuilder();
        int fac = factorial(n);
        for (int remaining = n; remaining > 0; remaining--) {
            fac /= remaining; // (remaining - 1)!
            int index = (k + fac - 1) / fac; // ceil(k / fac)
            result.append(unused.remove(index - 1));
            k -= fac * (index - 1);
        }
        return result.toString();
    }

    private int factorial(int n) {
        int result = 1;
        for (int i = 2; i <= n; i++) {
            result = Math.multiplyExact(result, i);
        }
        return result;
    }

    public static void main(String[] args) {
        GetKthPermutation gp = new GetKthPermutation();
        System.out.println(gp.getPermutation(6, 343));
        System.out.println(gp.getPermutation(3, 3)); // 213
    }
}
