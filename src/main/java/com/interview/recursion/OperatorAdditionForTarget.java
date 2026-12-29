package com.interview.recursion;

import java.util.ArrayList;
import java.util.List;

/**
 * Date 02/23/2016
 * @author mohan rao
 *
 * Given a string eg. 123 and target e.g 6. Put operators *, +, - between 123 so that it evaluates to 6
 *
 * DFS over every split of the digits. To honour * precedence the value of the last multiplicative term
 * is carried along, so a * can undo that term and re-apply it multiplied: total - last + last * num.
 * Time complexity O(4^n * n), space complexity O(n).
 *
 * https://leetcode.com/problems/expression-add-operators/
 */
public class OperatorAdditionForTarget {
    public List<String> addOperators(String num, int target) {
        List<String> result = new ArrayList<>();
        if (num.isEmpty()) {
            return result;
        }
        dfs(num, 0, target, 0, 0, result, new StringBuilder());
        return result;
    }

    private void dfs(String nums, int pos, int target, long runningTotal, long multiplicationVal, List<String> result, StringBuilder buff) {
        if (pos == nums.length()) {
            if (runningTotal == target) {
                result.add(buff.toString());
            }
            return;
        }

        for (int i = pos; i < nums.length(); i++) {

            if (i != pos && nums.charAt(pos) == '0') {
                break;
            }
            String subStr = nums.substring(pos, i + 1);
            long num = Long.parseLong(subStr);
            int len = buff.length();
            if (pos == 0) {
                dfs(nums, i + 1, target, num, num, result, buff.append(subStr));
                buff.setLength(len);
                continue;
            }
            dfs(nums, i + 1, target, runningTotal + num, num, result, buff.append('+').append(subStr));
            buff.setLength(len);
            dfs(nums, i + 1, target, runningTotal - num, -num, result, buff.append('-').append(subStr));
            buff.setLength(len);
            dfs(nums, i + 1, target, runningTotal - multiplicationVal + multiplicationVal * num, multiplicationVal * num,
                    result, buff.append('*').append(subStr));
            buff.setLength(len);
        }
    }

    public static void main(String[] args) {
        OperatorAdditionForTarget p = new OperatorAdditionForTarget();
        List<String> result = p.addOperators("1234", -1);
        result.forEach(System.out::println);
    }
}