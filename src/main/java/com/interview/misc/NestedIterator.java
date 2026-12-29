package com.interview.misc;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Date 04/17/2017
 * @author mohan rao
 *
 * Given a nested list of integers, implement an iterator to flatten it.
 * Each element is either an integer, or a list -- whose elements may also be integers or other lists.
 * Example 1:
 * Given the list [[1,1],2,[1,1]],
 * By calling next repeatedly until hasNext returns false, the order of elements returned by next should be: [1,1,2,1,1].
 * <p>
 * A stack of iterators tracks the current position at every nesting level; hasNext() advances lazily until it
 * finds the next integer. Each element is visited once, so iterating everything is O(total elements); space is
 * O(nesting depth).
 *
 * https://leetcode.com/problems/flatten-nested-list-iterator/
 */
public class NestedIterator implements Iterator<Integer> {
    private final Deque<Iterator<NestedInteger>> stack = new ArrayDeque<>();
    private Integer nextVal = null;

    public NestedIterator(List<NestedInteger> nestedList) {
        stack.push(nestedList.iterator());
    }

    @Override
    public Integer next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Integer val = nextVal;
        nextVal = null;
        return val;
    }

    @Override
    public boolean hasNext() {
        if (nextVal != null) {
            return true;
        }
        while (!stack.isEmpty()) {
            Iterator<NestedInteger> itr = stack.peek();
            if (!itr.hasNext()) {
                stack.pop();
                continue;
            }
            NestedInteger ni = itr.next();
            if (ni.isInteger()) {
                nextVal = ni.getInteger();
                return true;
            }
            stack.push(ni.getList().iterator());
        }
        return false;
    }
}

interface NestedInteger {
    boolean isInteger();
    Integer getInteger();
    List<NestedInteger> getList();
}
