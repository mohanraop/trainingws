package com.interview.graph;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/**
 * Date 04/06/2013
 * @author mohan rao
 *
 * Indexed binary min-heap: a binary heap combined with a hash map from key to heap position,
 * which allows decrease-key (needed by Dijkstra and Prim).
 * <ul>
 * <li>extractMin - O(log n)</li>
 * <li>add - O(log n)</li>
 * <li>containsData - O(1)</li>
 * <li>decrease - O(log n)</li>
 * <li>getWeight - O(1)</li>
 * </ul>
 */
public class BinaryMinHeap<T> {

    private final List<Node> allNodes = new ArrayList<>();
    private final Map<T, Integer> nodePosition = new HashMap<>();

    public class Node {
        int weight;
        T key;

        Node(int weight, T key) {
            this.weight = weight;
            this.key = key;
        }
    }

    /**
     * Checks whether the key exists in heap or not.
     */
    public boolean containsData(T key) {
        return nodePosition.containsKey(key);
    }

    /**
     * Add key and its weight to the heap.
     */
    public void add(int weight, T key) {
        allNodes.add(new Node(weight, key));
        int current = allNodes.size() - 1;
        nodePosition.put(key, current);
        siftUp(current);
    }

    /**
     * Get the heap min without extracting the key.
     */
    public T min() {
        ensureNotEmpty();
        return allNodes.getFirst().key;
    }

    /**
     * Checks whether the heap is empty or not.
     */
    public boolean empty() {
        return allNodes.isEmpty();
    }

    /**
     * Decreases the weight of given key to newWeight.
     */
    public void decrease(T data, int newWeight) {
        Integer position = nodePosition.get(data);
        if (position == null) {
            throw new NoSuchElementException("Key not in heap: " + data);
        }
        allNodes.get(position).weight = newWeight;
        siftUp(position);
    }

    /**
     * Get the weight of given key, or null if the key is not in the heap.
     */
    public Integer getWeight(T key) {
        Integer position = nodePosition.get(key);
        return position == null ? null : allNodes.get(position).weight;
    }

    /**
     * Removes and returns the min node of the heap.
     */
    public Node extractMinNode() {
        ensureNotEmpty();
        Node minNode = allNodes.getFirst();
        Node last = allNodes.removeLast();
        nodePosition.remove(minNode.key);
        if (!allNodes.isEmpty()) {
            allNodes.set(0, last);
            nodePosition.put(last.key, 0);
            siftDown(0);
        }
        return minNode;
    }

    /**
     * Extract min value key from the heap.
     */
    public T extractMin() {
        return extractMinNode().key;
    }

    private void siftUp(int current) {
        while (current > 0) {
            int parent = (current - 1) / 2;
            if (allNodes.get(parent).weight <= allNodes.get(current).weight) {
                break;
            }
            swap(parent, current);
            current = parent;
        }
    }

    private void siftDown(int current) {
        int size = allNodes.size();
        while (true) {
            int left = 2 * current + 1;
            int right = left + 1;
            if (left >= size) {
                break;
            }
            int smaller = (right < size && allNodes.get(right).weight < allNodes.get(left).weight) ? right : left;
            if (allNodes.get(current).weight <= allNodes.get(smaller).weight) {
                break;
            }
            swap(current, smaller);
            current = smaller;
        }
    }

    private void swap(int i, int j) {
        Node a = allNodes.get(i);
        Node b = allNodes.get(j);
        allNodes.set(i, b);
        allNodes.set(j, a);
        nodePosition.put(b.key, i);
        nodePosition.put(a.key, j);
    }

    private void ensureNotEmpty() {
        if (allNodes.isEmpty()) {
            throw new NoSuchElementException("Heap is empty");
        }
    }

    private void printPositionMap() {
        System.out.println(nodePosition);
    }

    public void printHeap() {
        for (Node n : allNodes) {
            System.out.println(n.weight + " " + n.key);
        }
    }

    public static void main(String[] args) {
        BinaryMinHeap<String> heap = new BinaryMinHeap<>();
        heap.add(3, "mohan");
        heap.add(4, "Ani");
        heap.add(8, "Vijay");
        heap.add(10, "Pramila");
        heap.add(5, "rao");
        heap.add(6, "NTF");
        heap.add(2, "AFR");
        heap.decrease("Pramila", 1);
        heap.printHeap();
        heap.printPositionMap();
        while (!heap.empty()) {
            System.out.print(heap.extractMin() + " ");
        }
        System.out.println();
    }
}
