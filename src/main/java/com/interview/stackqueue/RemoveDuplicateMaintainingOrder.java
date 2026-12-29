package com.interview.stackqueue;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/**
 * Date 02/29/2016
 * @author mohan rao
 *
 * Given a string remove duplicates from the string maintaining order
 * and getting lexicographically smallest string.
 *
 * Monotonic stack: pop a larger character from the stack if it occurs again later, then push the current one.
 * O(n) time, O(distinct characters) space.
 *
 * Reference:
 * https://leetcode.com/problems/remove-duplicate-letters/
 */
public class RemoveDuplicateMaintainingOrder {

    public String removeDuplicateLetters(String s) {
        Map<Character, Integer> remaining = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            remaining.merge(s.charAt(i), 1, Integer::sum);
        }
        Deque<Character> stack = new ArrayDeque<>();
        Set<Character> inStack = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            remaining.merge(ch, -1, Integer::sum);
            if (inStack.contains(ch)) {
                continue;
            }
            while (!stack.isEmpty() && stack.peekFirst() > ch && remaining.get(stack.peekFirst()) > 0) {
                inStack.remove(stack.pollFirst());
            }
            stack.offerFirst(ch);
            inStack.add(ch);
        }
        StringBuilder sb = new StringBuilder(stack.size());
        while (!stack.isEmpty()) {
            sb.append(stack.pollLast());
        }
        return sb.toString();
    }

    public static void main(String[] args) {
        RemoveDuplicateMaintainingOrder rm = new RemoveDuplicateMaintainingOrder();
        System.out.println(rm.removeDuplicateLetters("cbacdcbc")); // acdb
    }
}
