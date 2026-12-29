package com.interview.stackqueue;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Date 04/18/2016
 * @author mohan rao
 *
 * Given an absolute path for a file (Unix-style), simplify it.
 * For example,
 * path = "/home/", => "/home"
 * path = "/a/./b/../../c/", => "/c"
 *
 * Use a deque as a stack of directory names: ".." pops, "." and empty parts are skipped.
 *
 * Space complexity O(n)
 * Time complexity O(n)
 *
 * https://leetcode.com/problems/simplify-path/
 */
public class SimplyPath {

    public String simplifyPath(String path) {
        Deque<String> stack = new ArrayDeque<>();
        for (String part : path.split("/")) {
            if (part.isEmpty() || part.equals(".")) {
                continue;
            }
            if (part.equals("..")) {
                stack.pollLast();
            } else {
                stack.offerLast(part);
            }
        }
        return "/" + String.join("/", stack);
    }

    public static void main(String[] args) {
        SimplyPath mfc = new SimplyPath();
        System.out.println(mfc.simplifyPath("/home/tusrao"));
        System.out.println(mfc.simplifyPath("/a/./b/../../c/"));
        System.out.println(mfc.simplifyPath("/../"));
    }
}
