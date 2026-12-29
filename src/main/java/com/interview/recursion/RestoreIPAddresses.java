package com.interview.recursion;

import java.util.ArrayList;
import java.util.List;

/**
 * Date 04/04/2016
 * @author mohan rao
 *
 * Given a string containing only digits, restore it by returning all possible valid IP address combinations.
 * Backtracking over the 4 parts; each part is 1-3 digits, at most 255 and without a leading zero.
 * Branches are cut when the remaining digits cannot fill the remaining parts.
 * Time complexity O(3^4) = O(1) for valid lengths, space complexity O(1).
 *
 * Reference
 * https://leetcode.com/problems/restore-ip-addresses/
 */
public class RestoreIPAddresses {
    public List<String> restoreIpAddresses(String s) {
        List<String> result = new ArrayList<>();
        if (s == null || s.length() < 4 || s.length() > 12) {
            return result;
        }
        restoreIpAddressesUtil(s, 0, 0, result, new ArrayList<>());
        return result;
    }

    private void restoreIpAddressesUtil(String s, int start, int count, List<String> result, List<String> current) {
        int remainingDigits = s.length() - start;
        int remainingParts = 4 - count;
        if (remainingParts == 0) {
            if (remainingDigits == 0) {
                result.add(String.join(".", current));
            }
            return;
        }
        if (remainingDigits < remainingParts || remainingDigits > 3 * remainingParts) {
            return;
        }
        for (int i = start; i < s.length() && i < start + 3; i++) {
            if (i != start && s.charAt(start) == '0') {
                break;
            }
            String ip = s.substring(start, i + 1);
            if (Integer.parseInt(ip) > 255) {
                break;
            }
            current.add(ip);
            restoreIpAddressesUtil(s, i + 1, count + 1, result, current);
            current.removeLast();
        }
    }
}
