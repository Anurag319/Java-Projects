package com.learnmultithread.ThreadPools.ExecutorFramework.Countdownlatch;

import java.util.concurrent.*;


// Countdownlatch is used when we need multiple thread to wait to get completed
// countdownlatch is not reusable
// for that we use CyclicBarrier

public class WithCountdownlatchAndManualThreads {


    public static void main(String[] args) throws InterruptedException {

        int numberOfServices = 3;
        ExecutorService executorService = Executors.newFixedThreadPool(numberOfServices);

        CountDownLatch latch = new CountDownLatch(numberOfServices);

        for(int i=0;i<numberOfServices;i++){
            new Thread(new DependentService2(latch)).start();
        }
        latch.await(5, TimeUnit.SECONDS);
        System.out.println("Main");
//        Main
//        Thread-2 service started.
//        Thread-1 service started.
//        Thread-0 service started.


        // if uses executorService.shutdown, so it will end the breakdown running threads
        executorService.shutdownNow();
    }
}

// Callable is interface that goes in constructor of ExecutorService which creates new thread pools
// and .submit used to run those threads

class DependentService2 implements Runnable {

    private final CountDownLatch latch;

    DependentService2(CountDownLatch latch) {
        this.latch = latch;
    }

    @Override
    public void run(){
        try{
            Thread.sleep(7000);
            System.out.println(Thread.currentThread().getName() + " service started. ");
        }catch (Exception e){

        }finally {
            latch.countDown();
        }
    }
}