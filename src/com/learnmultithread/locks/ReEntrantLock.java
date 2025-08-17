package com.learnmultithread.locks;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class ReEntrantLock {

    Lock lock = new ReentrantLock();


    // Looks like this is going to be deadlock, but reentrantlock says, I dont do this for same thread, outerMethod and innerMethod
    // uses same thread, so its going to increase count of lock taking and decrement that count while unlocking
    public void outerMethod(){
        lock.lock();
        // Or lock.Interruptibilty - it says New thread coming is in blocked waiting state, so thread can not interrupt simply , thread
        // has to wait but with this, it will make it interruptable
        try{
            System.out.println("Outer method");
            innerMethod();
        }finally {
            lock.unlock();
        }
    }

    public void innerMethod(){
        lock.lock();
        try{
            System.out.println("Inner method");
        }finally {
            lock.unlock();
        }
    }


    public static void main(String[] args) {
        ReEntrantLock example = new ReEntrantLock();
        example.outerMethod();
    }
}
