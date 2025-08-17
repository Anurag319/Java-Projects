package com.learnmultithread.ThreadPools.ExecutorFramework.Countdownlatch;

import java.util.concurrent.Callable;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class WithCountdownlatch {


    public static void main(String[] args) throws InterruptedException {

        int numberOfServices = 3;
        ExecutorService executorService = Executors.newFixedThreadPool(numberOfServices);

        CountDownLatch latch = new CountDownLatch(numberOfServices);

        executorService.submit(new DependentService1(latch));
        executorService.submit(new DependentService1(latch));
        executorService.submit(new DependentService1(latch));
        latch.await();

        System.out.println("Main");
        executorService.shutdown();
    }
}

// Callable is interface that goes in constructor of ExecutorService which creates new thread pools
// and .submit used to run those threads

class DependentService1 implements Callable<String> {

    private final CountDownLatch latch;

    DependentService1(CountDownLatch latch) {
        this.latch = latch;
    }

    @Override
    public String call() throws Exception{
        try{
            System.out.println(Thread.currentThread().getName() + " service started. ");
            Thread.sleep(2000);
        }finally {
            latch.countDown();
        }
        return "Ok";
    }
}