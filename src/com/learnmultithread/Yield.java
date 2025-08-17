package com.learnmultithread;



// Without yield
//t2 is running
//t2 is running
//t2 is running
//t1 is running
//t2 is running
//t1 is running
//t1 is running
//t2 is running
//t1 is running
//t1 is running


// With yield - more random


public class Yield extends Thread {

    public Yield(String name){
        super(name);
    }

    @Override
    public void run() {
        for(int i=0;i<5;i++){
            System.out.println(Thread.currentThread().getName() + " is running");
//            Thread.yield(); // gives chance to other thread
        }
    }

    public static void main(String[] args) {

        Yield t1 = new Yield("t1");
        Yield t2 = new Yield("t2");
        t1.start();
        t2.start();
    }
}
