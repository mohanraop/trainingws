package com.interview.linklist;

import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Date 02/11/2016
 * @author mohan rao
 *
 * LRU cache using an access-ordered {@link LinkedHashMap} that evicts its eldest entry once it grows past
 * the capacity. get and set are O(1).
 *
 * Reference
 * https://leetcode.com/problems/lru-cache/
 */
public class LRUCacheLeetCode {

    private final Map<Integer, Integer> map;

    public LRUCacheLeetCode(int capacity) {
        this.map = new MyMap(capacity);
    }

    public int get(int key) {
        Integer val = map.get(key);
        return val == null ? -1 : val;
    }

    public void set(int key, int value) {
        map.put(key, value);
    }

    private static class MyMap extends LinkedHashMap<Integer, Integer> {
        private final int capacity;

        MyMap(int capacity) {
            super(capacity, 0.75f, true);
            this.capacity = capacity;
        }

        @Override
        protected boolean removeEldestEntry(Map.Entry<Integer, Integer> entry) {
            return size() > capacity;
        }
    }
}
