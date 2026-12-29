package com.interview.multithreaded;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Date 03/05/2015
 * @author tusrao
 *
 * Write a program which keeps min and max value in threadsafe way
 * Support 3 apis
 * void updateMinMax(int val)
 * int getMin()
 * int getMax()
 *
 * Solution
 * Lock-free compare-and-set loops on AtomicInteger: read the current value, give up if the new value
 * would not improve it, otherwise CAS and retry if another thread changed it in between.
 * (Equivalent library shortcut: {@code min.accumulateAndGet(value, Math::min)}.)
 *
 * @ThreadSafe
 */
public class MinMaxKeeper {

    private final AtomicInteger min = new AtomicInteger(Integer.MAX_VALUE);
    private final AtomicInteger max = new AtomicInteger(Integer.MIN_VALUE);

    /**
     * Threadsafe way of updating min and max
     */
    public void updateMinMax(int value) {
        int minVal;
        do {
            minVal = min.get();
            if (value >= minVal) {
                break;
            }
        } while (!min.compareAndSet(minVal, value));

        int maxVal;
        do {
            maxVal = max.get();
            if (value <= maxVal) {
                break;
            }
        } while (!max.compareAndSet(maxVal, value));
    }

    public int getMin() {
        return min.get();
    }

    public int getMax() {
        return max.get();
    }

    public static void main(String[] args) {
        MinMaxKeeper mmKeeper = new MinMaxKeeper();
        try (ExecutorService executors = Executors.newFixedThreadPool(100)) {
            for (int i = 0; i < 100_000; i++) {
                executors.execute(new GenerateRand(mmKeeper, i));
            }
        }
        // values are random in [0, 1000000) except for two planted extremes
        System.out.println("min = " + mmKeeper.getMin() + " (expected -1)");
        System.out.println("max = " + mmKeeper.getMax() + " (expected 1000001)");
    }

    static class GenerateRand implements Runnable {
        private final int index;
        private final MinMaxKeeper mmKeeper;

        GenerateRand(MinMaxKeeper mmKeeper, int index) {
            this.index = index;
            this.mmKeeper = mmKeeper;
        }

        @Override
        public void run() {
            int rand = switch (index) {
                case 999 -> -1;
                case 1001 -> 1_000_001;
                default -> ThreadLocalRandom.current().nextInt(1_000_000);
            };
            mmKeeper.updateMinMax(rand);
        }
    }
}
