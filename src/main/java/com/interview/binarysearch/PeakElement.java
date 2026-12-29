package com.interview.binarysearch;

/**
 * @author mohan rao
 * Date 01/17/2107
 * A peak element is an element that is greater than its neighbors. Find index of peak element in the array.
 *
 * Binary search: if nums[mid] < nums[mid + 1] there is a peak to the right of mid, otherwise there is one at
 * mid or to its left (assuming the ends are bordered by -infinity).
 *
 * Space complexity is O(1)
 * Time complexity is O(log n)
 *
 * https://leetcode.com/problems/find-peak-element/
 */
public class PeakElement {

    public int findPeakElement(int[] nums) {
        // no Integer.MIN_VALUE sentinels, so arrays containing MIN_VALUE are handled too
        int low = 0;
        int high = nums.length - 1;
        while (low < high) {
            int middle = (low + high) >>> 1;
            if (nums[middle] < nums[middle + 1]) {
                low = middle + 1;
            } else {
                high = middle;
            }
        }
        return low;
    }

    public static void main(String args[]){
        int arr[] = {10,5,15,2,23,90,67};
        PeakElement pe = new PeakElement();
        System.out.println(pe.findPeakElement(arr));
        int arr1[] = {10,20,30,40,50};
        System.out.println(pe.findPeakElement(arr1));
        int arr2[] = {100,90,80,70,60};
        System.out.println(pe.findPeakElement(arr2));
                
    }
}
