package com.corejava.collection;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/**
 * Structural modification of an {@link ArrayList} while it is being iterated: an index loop never
 * notices, but every iterator-based traversal is fail-fast and throws {@link ConcurrentModificationException}.
 * Each fail-fast demo is caught so the following demos still run; the counters show how far each one got.
 */
public class FailFastFailSafeForLoops {
    public static void main(String[] args) {
        List<Integer> integerList = new ArrayList<>(List.of(10, 3, 2, 1));

        // plain index loop: no iterator, so no CME (it simply sees the appended element)
        for (int index = 0; index < integerList.size(); index++) {
            System.out.println(integerList.get(index));
            if (index == 2) {
                integerList.add(1);
            }
        }

        // fail fast: the ArrayList spliterator only checks modCount after the whole traversal,
        // so every element is visited (and an element added each time) before the CME is thrown
        AtomicInteger k = new AtomicInteger();
        runFailFast("stream().forEach", k, () -> integerList.stream().forEach(e -> {
            k.getAndIncrement();
            System.out.println(e);
            integerList.add(10);
        }));

        // fail fast: ArrayList.forEach checks modCount on every step, so it stops after one element
        AtomicInteger j = new AtomicInteger();
        runFailFast("Iterable.forEach", j, () -> integerList.forEach(e -> {
            j.getAndIncrement();
            System.out.println(e);
            integerList.add(10);
        }));

        // fail fast: Iterator.next() throws on the call after the modification
        AtomicInteger itrCount = new AtomicInteger();
        runFailFast("explicit Iterator", itrCount, () -> {
            Iterator<Integer> itr = integerList.iterator();
            while (itr.hasNext()) {
                System.out.println(itr.next());
                itrCount.getAndIncrement();
                integerList.add(10);
            }
        });

        // fail fast: enhanced for uses an Iterator under the hood
        AtomicInteger forEachCount = new AtomicInteger();
        runFailFast("enhanced for", forEachCount, () -> {
            for (int temp : integerList) {
                System.out.println(temp);
                if (forEachCount.incrementAndGet() == 2) {
                    integerList.remove(1);
                }
            }
        });

        // fail safe: CopyOnWriteArrayList iterates over a snapshot, so modification is allowed
        List<Integer> snapshotList = new CopyOnWriteArrayList<>(List.of(10, 3, 2, 1));
        for (int e : snapshotList) {
            snapshotList.add(e * 100);
        }
        System.out.println("CopyOnWriteArrayList after loop: " + snapshotList);
    }

    private static void runFailFast(String name, AtomicInteger visited, Runnable demo) {
        try {
            demo.run();
            System.out.println(name + ": completed without CME");
        } catch (ConcurrentModificationException e) {
            System.out.println(name + ": ConcurrentModificationException after " + visited.get() + " element(s)");
        }
    }
}
