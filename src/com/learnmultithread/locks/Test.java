package com.learnmultithread.locks;



// There are 2 types of locks :

//1. Intrinsic : These are built into every object in Java. You don't see them, but they're there. When you use a synchronized
//keyword, you're using these automatic locks.
//2. Explicit : These are more advanced locks you can control yourself using the lock class from java.util.concurrent.locks.
//You explicitly say when to lock and unlock, giving you more control over how and when people can write in the notebook.


// ReentrantLock() example

// Fairness of Lock, 3 threads running , so if one acquire then it will complete, but ordering of threads to acquire lock depends
//upon OS scheduling

// Lock is better than synchronized
// 1. Because it allows fairness
// 2. Indefinity block occuring in synchronized
// 3. No interruptibility in synchronized
// 4. Read/write lock in locking - synchronized can not distinguish between read write lock

public class Test {

    public static void main(String[] args) {
        BankAccount bankAccount = new BankAccount();
        BankAccountLock bankAccountLock = new BankAccountLock();

        // You can create seperate class and implement runnable interface or create am anonymous class
        Runnable task = new Runnable() {
            @Override // Anonymous method
            public void run() {
                try {
//                    bankAccount.withdraw(50);
                    bankAccountLock.withdraw(50);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        // First thread1 performing task, withdrawing money and waiting for 3 seconds and then thread2 performed its task
        // It is causing heavy wait time
        Thread t1 = new Thread(task, "Thread 1");
        Thread t2 = new Thread(task, "Thread 2");

        t1.start();
        t2.start();
    }
}
