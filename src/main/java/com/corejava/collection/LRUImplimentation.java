package com.corejava.collection;

import java.util.HashMap;
import java.util.Map;
import java.util.StringJoiner;

/**
 * Least-recently-used cache of int values built from a {@link HashMap} plus a doubly linked list.
 * The head is the least recently used entry, the tail the most recent. put/get are O(1).
 */
class LRU {
    private final int maxCapacity;
    private final Map<Integer, Node> cache;
    private Node header;
    private Node tail;

    LRU(int maxCapacity) {
        if (maxCapacity <= 0) {
            throw new IllegalArgumentException("capacity must be positive: " + maxCapacity);
        }
        this.maxCapacity = maxCapacity;
        this.cache = new HashMap<>();
    }

    /** Inserts {@code val} as most recently used, evicting the least recently used value when full. */
    public void put(int val) {
        Node node = cache.get(val);
        if (node != null) {
            unlink(node);
            linkLast(node);
            return;
        }
        if (cache.size() == maxCapacity) {
            cache.remove(header.val);
            unlink(header);
        }
        node = new Node(val);
        linkLast(node);
        cache.put(val, node);
    }

    /** Returns whether {@code val} is cached, marking it most recently used if so. */
    public boolean get(int val) {
        Node node = cache.get(val);
        if (node == null) {
            return false;
        }
        unlink(node);
        linkLast(node);
        return true;
    }

    private void linkLast(Node node) {
        node.previous = tail;
        node.next = null;
        if (tail == null) {
            header = node;
        } else {
            tail.next = node;
        }
        tail = node;
    }

    private void unlink(Node node) {
        if (node.previous == null) {
            header = node.next;
        } else {
            node.previous.next = node.next;
        }
        if (node.next == null) {
            tail = node.previous;
        } else {
            node.next.previous = node.previous;
        }
        node.previous = node.next = null;
    }

    @Override
    public String toString() {
        StringJoiner sj = new StringJoiner(", ", "[", "]");
        for (Node n = header; n != null; n = n.next) {
            sj.add(String.valueOf(n.val));
        }
        return sj.toString();
    }
}

class Node {
    final int val;
    Node next;
    Node previous;

    Node(int val) {
        this.val = val;
    }
}

public class LRUImplimentation {
    public static void main(String[] args) {
        LRU lru = new LRU(3);
        lru.put(1);
        lru.put(2);
        lru.put(3);
        System.out.println(lru);           // [1, 2, 3]
        lru.get(1);
        System.out.println(lru);           // [2, 3, 1]
        lru.put(4);                        // evicts 2
        System.out.println(lru);           // [3, 1, 4]
        System.out.println(lru.get(2));    // false
    }
}
