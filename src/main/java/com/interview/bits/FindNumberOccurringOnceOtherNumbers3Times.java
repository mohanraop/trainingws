package com.interview.bits;

/**
 * Every number appears 3 times except one. For each bit position, the count of 1s modulo 3 is that bit of
 * the single number. O(32 * n) time, O(1) space.
 * http://www.geeksforgeeks.org/find-the-element-that-appears-once/
 */
public class FindNumberOccurringOnceOtherNumbers3Times {

    public int getNumberOccurringOnce(int[] arr) {
        int result = 0;
        for (int i = 0; i < 32; i++) {
            int sum = 0;
            for (int num : arr) {
                sum += (num >>> i) & 1;
            }
            result |= (sum % 3) << i;
        }
        return result;
    }

    public static void main(String[] args) {
        FindNumberOccurringOnceOtherNumbers3Times fno = new FindNumberOccurringOnceOtherNumbers3Times();
        System.out.println(fno.getNumberOccurringOnce(new int[]{1, 1, 2, 5, 6, 1, 6, 6, 2, 2}));
        System.out.println(fno.getNumberOccurringOnce(new int[]{-4, 1, 1, -4, 1, -4, -7}));
    }
}
