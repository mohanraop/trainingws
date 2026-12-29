package com.interview.multithreaded;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Date 03/05/2015
 * @author tusrao
 *
 * Write a program which fills up boolean matrix from top left to bottom right with true.
 * This program should support two apis
 * 1) void updateMatrix() which sets the next unfilled position of the matrix to true
 * 2) boolean getVal(int x,int y) return boolean val at matrix[x][y]
 *
 * Solution
 * Use AtomicLong.incrementAndGet to hand out each cell index exactly once, so no two threads ever
 * write the same cell and no locking is needed for the writes.
 *
 * Note: a plain boolean[][] gives no visibility guarantee to a reader running concurrently with writers;
 * {@link #getVal} sees all writes once the writers are known to have finished (e.g. after
 * {@code ExecutorService.awaitTermination}/{@code close}), which is how the demo uses it.
 *
 * Test cases
 * 1) Try with single thread
 * 2) Try with multiple threads and big matrix size.
 */
public class FillupMatrix {

    private final boolean[][] matrix;
    private final int size;
    private final AtomicLong pos = new AtomicLong(-1);

    public FillupMatrix(int size) {
        if (size <= 0) {
            throw new IllegalArgumentException("size must be positive: " + size);
        }
        matrix = new boolean[size][size];
        this.size = size;
    }

    public void updateMatrix() {
        updateMatrix(pos.incrementAndGet());
    }

    private void updateMatrix(long pos) {
        // long arithmetic: size * size overflows int for size > 46340
        if (pos >= (long) size * size) {
            throw new IllegalStateException("Matrix is already full");
        }
        matrix[(int) (pos / size)][(int) (pos % size)] = true;
    }

    public boolean getVal(int x, int y) {
        return matrix[x][y];
    }

    public static void main(String[] args) {
        int size = 1000;
        FillupMatrix fum = new FillupMatrix(size);
        try (ExecutorService executor = Executors.newFixedThreadPool(10)) {
            for (int i = 0; i < size * size; i++) {
                executor.execute(fum::updateMatrix);
            }
        } // close() waits for all updates to finish

        long filled = 0;
        for (int i = 0; i < size; i++) {
            for (int j = 0; j < size; j++) {
                if (fum.getVal(i, j)) {
                    filled++;
                }
            }
        }
        System.out.println("Filled " + filled + " of " + ((long) size * size) + " cells");
    }
}
