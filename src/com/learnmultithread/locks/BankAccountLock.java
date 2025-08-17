package com.learnmultithread.locks;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class BankAccountLock {

    private int balance = 100;

    private final Lock lock = new ReentrantLock();

    public void withdraw(int amount) throws InterruptedException {
        System.out.println(Thread.currentThread().getName() + " attempting to withdraw " + amount);
        try{
            if(lock.tryLock(1000, TimeUnit.MILLISECONDS)){
                if(balance >= amount){
                    try{
                        System.out.println(Thread.currentThread().getName() + " proceeding with withdrawal");
                        Thread.sleep(3000);

                        balance -= amount;
                        System.out.println(Thread.currentThread().getName() + " completed withdrawal, remaining balance " + balance);

                    }catch (Exception e){
                        Thread.currentThread().interrupt(); // This is need to done to not loose information if this thread has issue, so any
                        // other thread can handle the potential issue in that time, else it will still be causing the delay
                    }finally {
                        lock.unlock();
                    }

                }else{
                    System.out.println(Thread.currentThread().getName() + " insufficient balance");
                }
            }else{
                System.out.println(Thread.currentThread().getName() + " could not acquire the lock, will try later");
            }
        }catch(Exception e){
            Thread.currentThread().interrupt();
        }

        // 2. Here we can handle the interrupted thread
        if(Thread.currentThread().isInterrupted()){
            //........
        }
    }
}
