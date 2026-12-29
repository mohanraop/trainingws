package com.interview.graph;

import java.util.ArrayList;
import java.util.List;
import java.util.NoSuchElementException;

/**
 * Array-backed binary max-heap of (weight, data) pairs.
 * add and extractMax are O(log n), max is O(1).
 */
public class BinaryMaxHeap<T> {

    private final List<Node> allNodes = new ArrayList<>();

    class Node {
        final int weight;
        final T data;

        Node(int weight, T data) {
            this.weight = weight;
            this.data = data;
        }
    }

    public void add(int weight, T data) {
        allNodes.add(new Node(weight, data));
        int current = allNodes.size() - 1;
        while (current > 0) {
            int parent = (current - 1) / 2;
            if (allNodes.get(parent).weight >= allNodes.get(current).weight) {
                break;
            }
            swap(parent, current);
            current = parent;
        }
    }

    private void swap(int i, int j) {
        Node tmp = allNodes.get(i);
        allNodes.set(i, allNodes.get(j));
        allNodes.set(j, tmp);
    }

    public T max() {
        ensureNotEmpty();
        return allNodes.getFirst().data;
    }

    public boolean empty() {
        return allNodes.isEmpty();
    }

    /**
     * Removes and returns the data with the largest weight.
     */
    public T extractMax() {
        ensureNotEmpty();
        T max = allNodes.getFirst().data;
        Node last = allNodes.removeLast();
        if (allNodes.isEmpty()) {
            return max;
        }
        allNodes.set(0, last);

        int size = allNodes.size();
        int current = 0;
        while (true) {
            int left = 2 * current + 1;
            int right = left + 1;
            if (left >= size) {
                break;
            }
            int larger = (right < size && allNodes.get(right).weight > allNodes.get(left).weight) ? right : left;
            if (allNodes.get(current).weight >= allNodes.get(larger).weight) {
                break;
            }
            swap(current, larger);
            current = larger;
        }
        return max;
    }

    /**
     * @deprecated misspelled name kept for compatibility; use {@link #extractMax()}.
     */
    @Deprecated
    public T extractMap() {
        return extractMax();
    }

    private void ensureNotEmpty() {
        if (allNodes.isEmpty()) {
            throw new NoSuchElementException("Heap is empty");
        }
    }

    public void printHeap() {
        for (Node n : allNodes) {
            System.out.println(n.weight + " " + n.data);
        }
    }

    public static void main(String[] args) {
        BinaryMaxHeap<String> heap = new BinaryMaxHeap<>();
        heap.add(3, "mohan");
        heap.add(4, "Ani");
        heap.add(8, "Vijay");
        heap.add(10, "Pramila");
        heap.add(5, "rao");
        heap.add(6, "NTF");
        heap.printHeap();
        while (!heap.empty()) {
            System.out.print(heap.extractMax() + " ");
        }
        System.out.println();
    }
}
