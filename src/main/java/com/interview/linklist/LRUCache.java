package com.interview.linklist;

import java.util.HashMap;
import java.util.Map;

/**
 * LRU cache built from a hash map plus a doubly linked list ({@code before} is the previous pointer).
 * The most recently used entry is at the head, the least recently used one at the tail.
 * All operations are O(1).
 *
 * http://www.geeksforgeeks.org/implement-lru-cache/
 * Test cases:
 * MAX_SIZE 1 and greater than 1
 * Delete when empty
 * Delete when full
 * Enter data more than max
 * Delete till cache is empty
 */
public class LRUCache {

    private Node head;
    private Node tail;
    private final Map<Integer, Node> map = new HashMap<>();
    private final int maxSize;

    public LRUCache(int size) {
        if (size < 1) {
            throw new IllegalArgumentException("Cache size must be at least 1");
        }
        maxSize = size;
    }

    /**
     * Marks {@code data} as most recently used, adding it if it is not cached yet.
     */
    public void used(int data) {
        Node node = map.get(data);
        if (node == null) {
            addIntoCache(data);
        } else if (node != head) {
            unlink(node);
            linkAtFront(node);
        }
    }

    /**
     * Adds {@code data} at the front, evicting the least recently used entry when the cache is full.
     */
    public void addIntoCache(int data) {
        if (map.containsKey(data)) {
            used(data);
            return;
        }
        if (map.size() == maxSize) {
            Node eldest = tail;
            unlink(eldest);
            map.remove(eldest.data);
        }
        Node newNode = Node.newNode(data);
        linkAtFront(newNode);
        map.put(data, newNode);
    }

    public void printCache() {
        for (Node temp = head; temp != null; temp = temp.next) {
            System.out.print(temp.data + " ");
        }
        System.out.println();
    }

    public boolean containsInCache(int data) {
        return map.containsKey(data);
    }

    public void deleteFromCache(int data) {
        Node node = map.remove(data);
        if (node != null) {
            unlink(node);
        }
    }

    private void unlink(Node node) {
        if (node.before == null) {
            head = node.next;
        } else {
            node.before.next = node.next;
        }
        if (node.next == null) {
            tail = node.before;
        } else {
            node.next.before = node.before;
        }
        node.before = null;
        node.next = null;
    }

    private void linkAtFront(Node node) {
        node.before = null;
        node.next = head;
        if (head != null) {
            head.before = node;
        }
        head = node;
        if (tail == null) {
            tail = node;
        }
    }

    public static void main(String[] args) {
        LRUCache lruCache = new LRUCache(5);
        lruCache.used(4);
        for (int data : new int[]{5, 6, 5, 9, 10, 11, 16, 10}) {
            lruCache.used(data);
            lruCache.printCache();
        }
        lruCache.deleteFromCache(10);
        lruCache.printCache();
        lruCache.deleteFromCache(9);
        lruCache.printCache();
    }
}
