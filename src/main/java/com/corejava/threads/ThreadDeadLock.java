package com.corejava.threads;

import java.lang.management.ManagementFactory;
import java.lang.management.ThreadInfo;
import java.lang.management.ThreadMXBean;

/**
 * Deadlock demo: {@code push} holds l1 and then needs l2 (via pop), while {@code pop} holds l2 and then needs l1
 * (via push). Two threads entering from opposite ends block each other forever. The threads are daemons and main
 * reports the deadlock through {@link ThreadMXBean}, so the program still exits.
 * The fix is a single global lock order (always l1 before l2).
 */
public class ThreadDeadLock {
    public static void main(String[] args) throws Exception {
        Stack s1 = new Stack(10);
        Thread t1 = new Thread(() -> {
            try {
                s1.push("test");
            } catch (Exception e) {
                System.out.println("t1: " + e);
            }
        }, "pusher");
        Thread t2 = new Thread(() -> {
            try {
                System.out.println(s1.pop());
            } catch (Exception e) {
                System.out.println("t2: " + e);
            }
        }, "popper");
        t1.setDaemon(true);
        t2.setDaemon(true);
        t1.start();
        Thread.sleep(100); // let the pusher put an element on the stack first
        t2.start();

        Thread.sleep(3000);
        ThreadMXBean mx = ManagementFactory.getThreadMXBean();
        long[] deadlocked = mx.findDeadlockedThreads();
        if (deadlocked == null) {
            System.out.println("no deadlock detected");
        } else {
            for (ThreadInfo info : mx.getThreadInfo(deadlocked)) {
                System.out.println(info.getThreadName() + " is blocked on " + info.getLockName()
                        + " held by " + info.getLockOwnerName());
            }
        }
        System.out.println("completed");
    }
}

class Stack {
    private final String[] ele;
    private volatile int size; // number of elements; read outside the locks in the bounds checks
    private final Object l1 = new Object();
    private final Object l2 = new Object();

    Stack(int capacity) {
        ele = new String[capacity];
    }

    public void push(String element) throws Exception {
        System.out.println("Push -- " + Thread.currentThread().getName());
        if (size >= ele.length) {
            throw new Exception("can not push more elements");
        }
        synchronized (l1) {
            ele[size++] = element;
            Thread.sleep(1000);
            pop(); // needs l2 while holding l1
        }
    }

    public String pop() throws Exception {
        System.out.println("Pop -- " + Thread.currentThread().getName());
        if (size <= 0) {
            throw new Exception("No elements in the stack");
        }
        synchronized (l2) {
            String element = ele[--size];
            System.out.println(element);
            Thread.sleep(1000);
            push("test"); // needs l1 while holding l2
            return element;
        }
    }
}
