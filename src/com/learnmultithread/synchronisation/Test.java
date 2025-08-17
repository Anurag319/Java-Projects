package com.learnmultithread.synchronisation;

public class Test {

    public static void main(String[] args) {
        Counter counter = new Counter();
        MyThread t1 = new MyThread(counter);
        MyThread t2 = new MyThread(counter);

        t1.start();
        t2.start();

        try{
            t1.join();
            t2.join();
        }catch (Exception e){}

        System.out.println(counter.getCount()); // Not getting exactly 20000, both thread reading the same count same time and increment
        // count
        // This is happening because both threads using the same resource (critical section) - leading to race condition
        // Handle this with synchronized keyword making this mutual exclusion

    }
}
