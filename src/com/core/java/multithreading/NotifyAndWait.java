package com.core.java.multithreading;

import java.util.concurrent.CountDownLatch;

public class NotifyAndWait {
    private static final Object lock = new Object();

    public static void main(String[] args) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Thread producer = new Thread(() -> {
            synchronized (lock) {
                System.out.println("Producer: Preparing data...");
                try { Thread.sleep(2000); } catch (InterruptedException e) {}
                System.out.println("Producer: Data ready, notifying...");
//                lock.notify(); // wake up waiting thread
                countDownLatch.countDown(); // signal that data is ready
            }
        });

        Thread consumer = new Thread(() -> {
            synchronized (lock) {
                try {
                    System.out.println("Consumer: Waiting for data...");
//                    lock.wait(); // releases the lock, waits for notify()
                    countDownLatch.await(); // wait until latch is released
                } catch (InterruptedException e) {}
                System.out.println("Consumer: Got data, processing...");
            }
        });

        producer.start();
        consumer.start();
    }
}
