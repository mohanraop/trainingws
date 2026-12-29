package com.interview.array;

import java.util.Arrays;

/**
 * Adds two non-negative numbers represented as arrays of decimal digits (most significant digit first),
 * e.g. {9,9} + {1} = {1,0,0}.
 *
 * Time complexity O(max(m, n))
 * Space complexity O(max(m, n))
 */
public class ArrayAddition {

    public int[] add(int[] arr1, int[] arr2) {
        int[] result = new int[Math.max(arr1.length, arr2.length)];
        int carry = 0;
        int i = arr1.length - 1;
        int j = arr2.length - 1;
        for (int k = result.length - 1; k >= 0; k--) {
            int sum = carry + (i >= 0 ? arr1[i--] : 0) + (j >= 0 ? arr2[j--] : 0);
            carry = sum / 10;
            result[k] = sum % 10;
        }
        if (carry == 0) {
            return result;
        }
        int[] withCarry = new int[result.length + 1];
        withCarry[0] = carry;
        System.arraycopy(result, 0, withCarry, 1, result.length);
        return withCarry;
    }

    public static void main(String[] args) {
        int[] arr1 = {9, 9, 9, 9, 9, 9, 9};
        int[] arr2 = {1, 6, 8, 2, 6, 7};
        ArrayAddition aa = new ArrayAddition();
        System.out.println(Arrays.toString(aa.add(arr1, arr2)));
    }
}
