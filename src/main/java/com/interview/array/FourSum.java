package com.interview.array;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/**
 * Date 07/31/2016
 * @author mohan rao
 *
 * Given an array S of n integers, are there elements a, b, c, and d in S such that a + b + c + d = target?
 * Find all unique quadruplets in the array which gives the sum of target.
 *
 * Sort, fix the first two numbers and find the remaining pair with two pointers. Sums are computed as long
 * so large inputs cannot overflow into false matches.
 *
 * Time complexity O(n^3)
 * Space complexity O(1) besides the output (the input array is sorted in place)
 *
 * Reference
 * https://leetcode.com/problems/4sum/
 */
public class FourSum {

    public List<List<Integer>> fourSum(int[] nums, int target) {
        if (nums.length < 4) {
            return List.of();
        }
        Arrays.sort(nums);
        int n = nums.length;
        List<List<Integer>> result = new ArrayList<>();
        for (int i = 0; i < n - 3; i++) {
            if (i != 0 && nums[i] == nums[i - 1]) {
                continue;
            }
            if ((long) nums[i] + nums[i + 1] + nums[i + 2] + nums[i + 3] > target) {
                break;
            }
            if ((long) nums[i] + nums[n - 3] + nums[n - 2] + nums[n - 1] < target) {
                continue;
            }
            for (int j = i + 1; j < n - 2; j++) {
                if (j != i + 1 && nums[j] == nums[j - 1]) {
                    continue;
                }
                if ((long) nums[i] + nums[j] + nums[j + 1] + nums[j + 2] > target) {
                    break;
                }
                if ((long) nums[i] + nums[j] + nums[n - 2] + nums[n - 1] < target) {
                    continue;
                }
                int low = j + 1;
                int high = n - 1;
                while (low < high) {
                    long sum = (long) nums[i] + nums[j] + nums[low] + nums[high];
                    if (sum == target) {
                        result.add(List.of(nums[i], nums[j], nums[low], nums[high]));
                        low++;
                        high--;
                        while (low < high && nums[low] == nums[low - 1]) {
                            low++;
                        }
                        while (low < high && nums[high] == nums[high + 1]) {
                            high--;
                        }
                    } else if (sum < target) {
                        low++;
                    } else {
                        high--;
                    }
                }
            }
        }
        return result;
    }

    public static void main(String[] args) {
        int[] nums1 = {1, 0, -1, 0, -2, 2};
        FourSum fourSum = new FourSum();
        System.out.println(fourSum.fourSum(nums1, 0));
        int[] big = {1_000_000_000, 1_000_000_000, 1_000_000_000, 1_000_000_000};
        System.out.println(fourSum.fourSum(big, -294_967_296));
    }
}
