package com.interview.bits;

import java.util.ArrayList;
import java.util.List;

/**
 * Date 03/12/2016
 * @author mohan rao
 *
 * Get the 2^n codes of the n-bit gray code sequence: the i-th code is i ^ (i >> 1).
 * Time and space O(2^n).
 *
 * Reference
 * https://leetcode.com/problems/gray-code/
 */
public class GrayCode {

    public List<Integer> grayCode(int n) {
        List<Integer> result = new ArrayList<>(1 << n);
        for (int i = 0; i < 1 << n; i++) {
            result.add(i ^ i >> 1);
        }
        return result;
    }

    public static void main(String[] args) {
        GrayCode gc = new GrayCode();
        System.out.println(gc.grayCode(4));
    }
}
