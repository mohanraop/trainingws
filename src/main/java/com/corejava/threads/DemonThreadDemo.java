package com.corejava.threads;

/** The JVM does not wait for daemon threads: "completed" is never printed because main exits first. */
public class DemonThreadDemo {
    public static void main(String[] args) {
        Thread t1 = new Thread(() -> {
            System.out.println("Started");
            try {
                Thread.sleep(5000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                return;
            }
            System.out.println("completed");
        });
        t1.setDaemon(true);
        t1.start();
        System.out.println("bye");
    }
}
