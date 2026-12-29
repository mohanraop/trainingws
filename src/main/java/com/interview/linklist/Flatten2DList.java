package com.interview.linklist;

import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Date 10/10/2016
 * @author mohan rao
 *
 * Implement an iterator to flatten a 2d vector. Empty inner lists are skipped.
 * next() and hasNext() are amortized O(1); extra space O(1).
 *
 * https://leetcode.com/problems/flatten-2d-vector/
 */
public class Flatten2DList implements Iterator<Integer> {
    private final List<List<Integer>> vector;
    private int currentList = 0;
    private int currentPos = 0;

    public Flatten2DList(List<List<Integer>> vec2d) {
        vector = vec2d;
    }

    @Override
    public Integer next() {
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        List<Integer> list = vector.get(currentList);
        Integer data = list.get(currentPos++);
        if (currentPos == list.size()) {
            currentPos = 0;
            currentList++;
        }
        return data;
    }

    @Override
    public boolean hasNext() {
        while (currentList < vector.size() && vector.get(currentList).isEmpty()) {
            currentList++;
        }
        return currentList < vector.size();
    }
}
