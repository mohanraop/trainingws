package com.interview.multithreaded;

import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadLocalRandom;
import java.util.concurrent.atomic.AtomicLongArray;

/**
 * Date 03/03/2015
 * @author tusrao
 *
 * Develop a software to count number of events in last 5 mins. You have to support two apis
 * 1) addEvent() -> It means increment event by 1
 * 2) getTotalEvents() -> Return total number of events in last 5 mins
 * 
 * Program should support millions of events every minute and should also provide multi-threading support
 * 
 * This class might not have 100% accuracy as far as events in last 5 mins are concerned. 
 * Since we are using circular queue last second information may not be very accurate.
 * 
 * Solution:
 * Keep a circular array of 300 AtomicLongs, one per second. PositionUpdater advances the position every
 * second and clears the slot it moves to. addEvent is O(1), getTotalEvents is O(300).
 * @Threadsafe
 */
public class RealTimeCounter {

    private final static int GRANULARITY = 300;
    private final AtomicLongArray counter = new AtomicLongArray(GRANULARITY);
    private volatile int pos = 0;
    
    private RealTimeCounter(){
        PositionUpdater positionUpdater = new PositionUpdater(this);
        positionUpdater.start();
    }
    
    private static volatile RealTimeCounter INSTANCE;
    
    public static RealTimeCounter getInstance(){
        if(INSTANCE == null){
            synchronized (RealTimeCounter.class) {
                if(INSTANCE == null){
                    INSTANCE = new RealTimeCounter();
                }
            }
        }
        return INSTANCE;
    }
    
    public long getTotalEvents(){
        long total = 0;
        for(int i=0; i < GRANULARITY; i++){
            total += counter.get(i);
        }
        return total;
    }
    
    public void addEvent(){
        counter.getAndIncrement(pos);
    }
    
    /** Called only by the single timer thread, so the read-modify-write of {@code pos} is not racy. */
    void incrementPosition(){
        int next = (pos + 1) % GRANULARITY;
        //first reset the value to 0 at next counter location, then publish the new position.
        counter.set(next, 0);
        pos = next;
    }
    
    public static void main(String[] args) throws InterruptedException {
        RealTimeCounter realTimeCounter = getInstance();
        final int totalEvents = 10000;
        CountDownLatch countDownLatch = new CountDownLatch(totalEvents);
        try (ExecutorService executor = Executors.newFixedThreadPool(10)) {
            for (int i = 0; i < totalEvents; i++) {
                executor.execute(() -> {
                    realTimeCounter.addEvent();
                    try {
                        Thread.sleep(ThreadLocalRandom.current().nextInt(10));
                    } catch (InterruptedException e) {
                        Thread.currentThread().interrupt();
                    } finally {
                        countDownLatch.countDown();
                    }
                });
            }
            countDownLatch.await();
        }
        System.out.println(realTimeCounter.getTotalEvents());
    }
}

class PositionUpdater extends TimerTask{

    private final RealTimeCounter realTimeCounter;
    private final Timer timer = new Timer(true);
    private static final int DELAY = 1000;
    PositionUpdater(RealTimeCounter realTimeCounter) {
        this.realTimeCounter = realTimeCounter;
    }
    
    public void start(){
        // fixed-rate so the position keeps advancing every second (schedule(task, delay) would run it only once)
        timer.scheduleAtFixedRate(this, DELAY, DELAY);
    }
    @Override
    public void run() {
        realTimeCounter.incrementPosition();
    }
}
