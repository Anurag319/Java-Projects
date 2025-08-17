package com.learnmultithread.synchronisation;

public class MyThread extends Thread{

    private Counter counter;

    @Override
    public void run() {
        for(int i=0;i<10000;i++){
            counter.increment();
        }
    }

    public MyThread(Counter counter){
        this.counter = counter;
    }
}
