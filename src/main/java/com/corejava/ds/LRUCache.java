package com.corejava.ds;

import java.util.HashMap;
import java.util.Map;

/**
 * LRU cache (LeetCode 146): HashMap for O(1) lookup plus a doubly linked list with sentinel head/tail.
 * Most recently used entries sit right after {@code head}; the eviction candidate is {@code tail.prev}.
 */
class LRUCache {

    private static final class Node {
        Node prev;
        Node next;
        final int key;
        int val;

        Node(int key, int val) {
            this.key = key;
            this.val = val;
        }
    }

    private final Node head = new Node(0, 0);
    private final Node tail = new Node(0, 0);
    private final int cap;
    private final Map<Integer, Node> map = new HashMap<>();

    public LRUCache(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("capacity must be positive: " + capacity);
        }
        this.cap = capacity;
        head.next = tail;
        tail.prev = head;
    }

    public int get(int key) {
        Node node = map.get(key);
        if (node == null) {
            return -1;
        }
        unlink(node);
        linkFirst(node);
        return node.val;
    }

    public void put(int key, int value) {
        Node node = map.get(key);
        if (node != null) {
            node.val = value;
            unlink(node);
            linkFirst(node);
            return;
        }
        if (map.size() == cap) {
            Node lru = tail.prev;
            unlink(lru);
            map.remove(lru.key);
        }
        node = new Node(key, value);
        linkFirst(node);
        map.put(key, node);
    }

    private void linkFirst(Node node) {
        Node headNext = head.next;
        node.prev = head;
        node.next = headNext;
        head.next = node;
        headNext.prev = node;
    }

    private void unlink(Node node) {
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    public static void main(String[] args) {
        LRUCache cache = new LRUCache(2);
        cache.put(1, 1);
        cache.put(2, 2);
        System.out.println(cache.get(1)); // 1
        cache.put(3, 3);                  // evicts 2
        System.out.println(cache.get(2)); // -1
        cache.put(4, 4);                  // evicts 1
        System.out.println(cache.get(1)); // -1
        System.out.println(cache.get(3)); // 3
        System.out.println(cache.get(4)); // 4
    }
}
