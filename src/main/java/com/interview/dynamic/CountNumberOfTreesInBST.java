package com.interview.dynamic;

/**
 * Count number of binary search tree created for array of size n (the nth Catalan number).
 * <p>
 * DP: time O(n^2), space O(n). Recursive version is exponential.
 * <p>
 * http://www.geeksforgeeks.org/program-nth-catalan-number/
 */
public class CountNumberOfTreesInBST {

    int countTreesRec(int numKeys) {
        if (numKeys <= 1) {
            return 1;
        }
        int sum = 0;
        for (int root = 1; root <= numKeys; root++) {
            int left = countTreesRec(root - 1);
            int right = countTreesRec(numKeys - root);
            sum += left * right;
        }
        return sum;
    }

    public int countTrees(int n) {
        if (n <= 1) {
            return 1;
        }
        int[] T = new int[n + 1];
        T[0] = 1;
        T[1] = 1;
        for (int i = 2; i <= n; i++) {
            for (int j = 0; j < i; j++) {
                T[i] += T[j] * T[i - j - 1];
            }
        }
        return T[n];
    }

    public static void main(String[] args) {
        CountNumberOfTreesInBST cnt = new CountNumberOfTreesInBST();
        System.out.println(cnt.countTrees(3));
        System.out.println(cnt.countTrees(4));
        System.out.println(cnt.countTreesRec(4));
    }
}
