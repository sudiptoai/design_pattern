package com.core.java.multithreading;

public class ClientThread extends Thread {
    @Override
    public void run() {
//        super.run();
        System.out.println(Thread.currentThread().getName());
        try {
            sleep(2000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

    }

    public static void main() throws InterruptedException {
        Thread t1 = new ClientThread();
        Thread t2 = new ClientThread();
        Thread t3 = new Thread(() -> {
            for (int i = 0; i < 5; i++) {
                try {
                    System.out.println(Thread.currentThread().getName());
                    Thread.sleep(1000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        });
        t1.start();
        System.out.println(Thread.currentThread().getName());

        sleep(1000);
        t2.start();
        System.out.println(Thread.currentThread().getName());
        t1.join();
        System.out.println(Thread.currentThread().getName());
        t3.start();
        t3.join(2000);
        System.out.println("end: "+Thread.currentThread().getName());
    }
}
