package com.interview.recursion;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Queue;

/**
 * Find longest absolute path to a file in a file system indicated by \n and \t.
 *
 * Solution 1 (recursive):
 * Create queue of file and its level. Then recurse from root towards file. Use level
 * to decide if next word in queue is in same level (so no more recursion) or next level so
 * going deep in recursion.
 *
 * Solution 2 (iterative):
 * Keep a stack of the directories on the current path. Before handling an entry, pop every directory whose
 * level is not smaller than the entry's level. If the entry is a file (contains '.') update the max,
 * otherwise push it. Maintain current length during push and pop.
 *
 * Time complexity O(n)
 * Space complexity O(n)
 *
 * https://leetcode.com/problems/longest-absolute-file-path/
 */
public class LongestAbsolutePath {

    private record Entry(String name, int level, boolean isFile) {

        static Entry parse(String line) {
            int tabs = countLeadingTabs(line);
            String name = line.substring(tabs);
            return new Entry(name, tabs, name.contains("."));
        }
    }

    public int lengthLongestPath(String input) {
        if (input.isEmpty()) {
            return 0;
        }
        Queue<Entry> queue = new ArrayDeque<>();
        for (String line : input.split("\n")) {
            if (!line.isEmpty()) {
                queue.offer(Entry.parse(line));
            }
        }
        return lengthLongestPath(queue, new Entry("", -1, false), 0);
    }

    private int lengthLongestPath(Queue<Entry> queue, Entry root, int currentLength) {
        if (root.isFile()) {
            // level is the number of '/' separators on the path to this file
            return currentLength + root.level();
        }
        int max = 0;
        while (!queue.isEmpty() && root.level() < queue.peek().level()) {
            Entry n = queue.poll();
            max = Math.max(max, lengthLongestPath(queue, n, n.name().length() + currentLength));
        }
        return max;
    }

    public int lengthLongestPathIterative(String input) {
        if (input.isEmpty()) {
            return 0;
        }
        // each element is {level, length of name + 1 for the '/'}
        Deque<int[]> stack = new ArrayDeque<>();
        int len = 0;
        int max = 0;
        for (String token : input.split("\n")) {
            int level = countLeadingTabs(token);
            String name = token.substring(level);
            while (!stack.isEmpty() && level <= stack.peek()[0]) {
                len -= stack.pop()[1];
            }
            if (name.contains(".")) {
                max = Math.max(max, len + name.length());
            } else {
                stack.push(new int[]{level, name.length() + 1});
                len += name.length() + 1;
            }
        }
        return max;
    }

    private static int countLeadingTabs(String line) {
        int i = 0;
        while (i < line.length() && line.charAt(i) == '\t') {
            i++;
        }
        return i;
    }

    public static void main(String[] args) {
        String input = "dir\n\tsubdir1\n\t\tfile1.ext\n\t\tsubsubdir1\n\tsubdir2\n\t\tsubsubdir2\n\t\t\tfile2.ext";
        LongestAbsolutePath lap = new LongestAbsolutePath();
        System.out.println(lap.lengthLongestPath(input));
        System.out.println(lap.lengthLongestPathIterative(input));
    }
}
