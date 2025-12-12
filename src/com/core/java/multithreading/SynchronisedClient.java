package com.core.java.multithreading;

public class SynchronisedClient extends Thread {
    SynchronisedClient(){
        super("SynchronisedClient");
    }
    public static void main(String[] args) throws InterruptedException {
        SynchronisedClass client = new SynchronisedClass();
        Thread t1 = new Thread(() -> client.increment());
        Thread t2 = new Thread(() -> client.increment());
        t1.start();
        t2.start();
        t1.join();
        t2.join();
        System.out.println(client.getCounter());
    }
}
