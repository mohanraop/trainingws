package com.interview.tree;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

/**
 * Date 10/08/2016
 * @author mohan rao
 *
 * Given a non-empty binary search tree and a target value, find k values in the BST that are closest to the target.
 *
 * Two stacks act as a predecessor and a successor iterator starting from the closest node; at each
 * step take whichever of the two is closer to the target.
 *
 * Time complexity O(h + k), space O(h)
 *
 * https://leetcode.com/problems/closest-binary-search-tree-value-ii/
 */
public class KClosestValueInBinaryTree {

    public List<Integer> closestKValues(Node root, double target, int k) {
        if (root == null || k == 0) {
            return new ArrayList<>();
        }

        Deque<Node> predecessor = new ArrayDeque<>();
        Deque<Node> successor = new ArrayDeque<>();

        double closestDiff = Double.MAX_VALUE;
        Node closestDiffNode = null;
        while (root != null) {
            predecessor.push(root);
            successor.push(root);
            if (Math.abs(target - root.data) < closestDiff) {
                closestDiff = Math.abs(target - root.data);
                closestDiffNode = root;
            }
            if (root.data == target) {
                break;
            } else if (target > root.data) {
                root = root.right;
            } else {
                root = root.left;
            }
        }

        while (predecessor.peek() != closestDiffNode) {
            predecessor.pop();
            successor.pop();
        }
        predecessor.pop();
        successor.pop();
        List<Integer> result = new ArrayList<>();
        result.add(closestDiffNode.data);
        Node prec = closestDiffNode;
        Node succ = closestDiffNode;
        k--;
        prec = predecessor(predecessor, prec);
        succ = successor(successor, succ);
        //stop early if the tree has fewer than k nodes
        while (k > 0 && (prec != null || succ != null)) {
            if (succ == null || (prec != null && Math.abs(target - prec.data) < Math.abs(target - succ.data))) {
                result.add(prec.data);
                prec = predecessor(predecessor, prec);
            } else {
                result.add(succ.data);
                succ = successor(successor, succ);
            }
            k--;
        }
        return result;
    }

    private Node predecessor(Deque<Node> stack, Node current) {
        if (current == null) {
            return null;
        }
        if (current.left != null) {
            stack.push(current);
            current = current.left;
            while (current.right != null) {
                stack.push(current);
                current = current.right;
            }
            return current;
        } else {
            while (!stack.isEmpty() && stack.peek().left == current) {
                current = stack.pop();
            }
            if (stack.isEmpty()) {
                return null;
            } else {
                return stack.pop();
            }
        }
    }

    private Node successor(Deque<Node> stack, Node current) {
        if (current == null) {
            return null;
        }
        if (current.right != null) {
            stack.push(current);
            current = current.right;
            while (current.left != null) {
                stack.push(current);
                current = current.left;
            }
            return current;
        } else {
            while (!stack.isEmpty() && stack.peek().right == current) {
                current = stack.pop();
            }
            if (stack.isEmpty()) {
                return null;
            } else {
                return stack.pop();
            }
        }
    }
}
