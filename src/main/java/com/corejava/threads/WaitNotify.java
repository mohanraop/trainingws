package com.corejava.threads;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

/**
 * wait/notify on a shared monitor: each scheduled run wakes the other waiting thread and then waits itself
 * (with a timeout), so two pool threads take turns printing.
 */
public class WaitNotify {
    public synchronized void print() {
        System.out.println(Thread.currentThread().getName());
        try {
            this.notify();
            this.wait(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) throws InterruptedException {
        WaitNotify wf = new WaitNotify();
        ScheduledExecutorService scheduledExecutorService = Executors.newScheduledThreadPool(2);

        System.out.println("scheduling two tasks every 1 second with an initial delay of 0 seconds");
        scheduledExecutorService.scheduleAtFixedRate(wf::print, 0, 1, TimeUnit.SECONDS);
        scheduledExecutorService.scheduleAtFixedRate(wf::print, 0, 1, TimeUnit.SECONDS);

        Thread.sleep(5000);
        scheduledExecutorService.shutdownNow(); // periodic tasks never finish on their own
        scheduledExecutorService.awaitTermination(2, TimeUnit.SECONDS);
        System.out.println("terminated = " + scheduledExecutorService.isTerminated());
    }
}
