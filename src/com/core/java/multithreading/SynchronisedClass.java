package com.core.java.multithreading;

public class SynchronisedClass {
    private int counter = 0;
    public synchronized void increment(){
        counter++;
    }
    public int getCounter(){
        return counter;
    }
}
