package com.interview.multithreaded;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Date 03/05/2015
 * @author tusrao
 *
 * Thread-safe word counter with two apis
 * 1) void addWord(String word) -> increment count of this word
 * 2) long getCount(String word) -> get count of this word
 *
 * Solution
 * Keep a concurrent map from word to AtomicLong. {@code computeIfAbsent} creates the counter atomically
 * the first time a word is seen; afterwards the counter is incremented lock-free.
 *
 * Test cases
 * One word updated by many threads
 * Many words updated by many threads
 *
 * @ThreadSafe
 */
public class CountingWord {

    private final ConcurrentMap<String, AtomicLong> map = new ConcurrentHashMap<>();

    public void addWord(String word) {
        map.computeIfAbsent(word, w -> new AtomicLong()).incrementAndGet();
    }

    public long getCount(String word) {
        AtomicLong count = map.get(word);
        return count == null ? 0 : count.get();
    }

    public static void main(String[] args) throws InterruptedException {
        final int total = 100_000;
        String[] words = {"word1", "word2", "word3"};
        CountDownLatch done = new CountDownLatch(words.length * total);
        CountingWord cw = new CountingWord();

        try (ExecutorService executor = Executors.newFixedThreadPool(20)) {
            for (String word : words) {
                for (int i = 0; i < total; i++) {
                    executor.execute(() -> {
                        cw.addWord(word);
                        // count down only after the work is done, otherwise await() proves nothing
                        done.countDown();
                    });
                }
            }
            done.await();
        }

        for (String word : words) {
            long count = cw.getCount(word);
            System.out.println(word + " -> " + count + (count == total ? " (ok)" : " (WRONG, expected " + total + ")"));
        }
    }
}
