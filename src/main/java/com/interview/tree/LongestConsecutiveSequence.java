package com.interview.tree;

/**
 * Created by mohan_rao on 4/1/16.
 *
 * Longest parent-to-child path in which each value is exactly one more than its parent.
 * Pre-order traversal carrying the current run length. Time O(n), space O(h).
 *
 * https://leetcode.com/problems/binary-tree-longest-consecutive-sequence/
 */
public class LongestConsecutiveSequence {
    private int max;

    public int longestConsecutive(Node root) {
        max = 0;
        longestConsecutiveUtil(root, null, 0);
        return max;
    }

    private void longestConsecutiveUtil(Node root, Node parent, int current) {
        if (root == null) {
            return;
        }
        //long arithmetic so that Integer.MAX_VALUE followed by Integer.MIN_VALUE is not seen as consecutive
        if (parent != null && root.data == (long) parent.data + 1) {
            current = current + 1;
        } else {
            current = 1;
        }
        max = Math.max(current, max);
        longestConsecutiveUtil(root.left, root, current);
        longestConsecutiveUtil(root.right, root, current);
    }
}
