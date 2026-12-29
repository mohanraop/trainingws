package com.interview.dynamic;

/**
 * Cut a rope of length num into integer pieces (at least one cut) to maximize the product of the lengths.
 * <p>
 * best[i] is the max product for length i when cutting is optional (so best[i] >= i).
 * The answer must make at least one cut: max over j of best[j] * best[num - j].
 * Time O(n^2), space O(n).
 * <p>
 * http://www.geeksforgeeks.org/dynamic-programming-set-36-cut-a-rope-to-maximize-product/
 */
public class MaximumProductCutting {

    public int maxProduct(int num) {
        if (num < 2) {
            return 0; //no cut is possible
        }
        int[] best = new int[num + 1];
        for (int i = 1; i <= num; i++) {
            best[i] = i;
            for (int j = 1; j <= i / 2; j++) {
                best[i] = Math.max(best[i], best[j] * best[i - j]);
            }
        }
        int result = 0;
        for (int j = 1; j <= num / 2; j++) {
            result = Math.max(result, best[j] * best[num - j]);
        }
        return result;
    }

    public static void main(String[] args) {
        MaximumProductCutting mpc = new MaximumProductCutting();
        System.out.println(mpc.maxProduct(13));
        System.out.println(mpc.maxProduct(3));
    }
}
