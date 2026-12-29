package com.interview.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Greedy attempt at splitting numbers into two equal-size groups whose sums are as close as possible.
 *
 * NOTE: this greedy approach is INCORRECT in general and is kept only as an example of why greedy fails here.
 * e.g. 1,6,6,8,9,10 - result should be 1,9,10 and 6,6,8 but greedy will break 9 and 10 into different sets.
 * See {@link TugOfWar} for an exact (backtracking) solution.
 *
 * Time complexity O(n log n)
 * Space complexity O(1) besides the output lists
 */
public class DivideNumbersInEqualGroupWithClosestSum {

    public void divide(int[] arr, List<Integer> list1, List<Integer> list2) {
        Arrays.sort(arr);
        int len = arr.length;
        int sum1 = 0;
        int sum2 = 0;
        for (int i = len - 1; i >= 0; i--) {
            if ((sum1 < sum2 && list1.size() < len / 2) || (list2.size() >= len / 2)) {
                list1.add(arr[i]);
                sum1 += arr[i];
            } else {
                list2.add(arr[i]);
                sum2 += arr[i];
            }
        }
    }

    public static void main(String[] args) {
        List<Integer> list1 = new ArrayList<>();
        List<Integer> list2 = new ArrayList<>();
        int[] arr = {15, 14, 13, 1, 3, 2};
        int[] arr1 = {23, 45, 34, 12, 11, 98, 99, 4, 189, 1, 7, 19, 105, 201};

        DivideNumbersInEqualGroupWithClosestSum dn = new DivideNumbersInEqualGroupWithClosestSum();
        dn.divide(arr, list1, list2);
        System.out.println(list1);
        System.out.println(list2);

        list1.clear();
        list2.clear();
        dn.divide(arr1, list1, list2);
        System.out.println(list1);
        System.out.println(list2);
    }
}
