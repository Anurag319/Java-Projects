package com.learnmultithread.synchronisation;

public class Counter {

    private int count = 0;

    // synchronized help in allow only one thread to access that block
//    public synchronized void  increment(){
//        count++;
//    }

    // OR

    // Shared resource
    // critical section
    // Race condition
    // Mutual Exclusion
    public void increment(){
        synchronized (this){
            count++;
        }
    }

    public void decrement(){
        count--;
    }

    public int getCount(){
        return count;
    }

}
