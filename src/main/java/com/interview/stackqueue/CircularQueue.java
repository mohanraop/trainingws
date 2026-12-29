package com.interview.stackqueue;

import java.util.NoSuchElementException;

/**
 * Fixed capacity FIFO queue on a circular array: head is the index of the first element and count the number
 * of elements, so the next free slot is (head + count) % capacity. All operations are O(1).
 */
public class CircularQueue<T> {

    private final Object[] data;
    private int head = 0;
    private int count = 0;

    public CircularQueue(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("size must be positive: " + size);
        }
        data = new Object[size];
    }

    /** @throws IllegalStateException if the queue is full */
    public void offer(T t) {
        if (isFull()) {
            throw new IllegalStateException("Queue is full");
        }
        data[(head + count) % data.length] = t;
        count++;
    }

    /** @throws NoSuchElementException if the queue is empty */
    @SuppressWarnings("unchecked")
    public T top() {
        if (isEmpty()) {
            throw new NoSuchElementException("Queue is empty");
        }
        return (T) data[head];
    }

    /** @throws NoSuchElementException if the queue is empty */
    public T poll() {
        T t = top();
        data[head] = null; // let the element be garbage collected
        head = (head + 1) % data.length;
        count--;
        return t;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public boolean isFull() {
        return count == data.length;
    }

    public static void main(String[] args) {
        CircularQueue<Integer> circularQueue = new CircularQueue<>(5);
        circularQueue.offer(1);
        circularQueue.offer(2);
        circularQueue.offer(3);
        System.out.println(circularQueue.poll());
        circularQueue.offer(4);
        circularQueue.offer(5);
        System.out.println(circularQueue.isFull());
        circularQueue.offer(6);
        System.out.println(circularQueue.isFull());
        while (!circularQueue.isEmpty()) {
            System.out.println(circularQueue.poll());
        }
    }
}
