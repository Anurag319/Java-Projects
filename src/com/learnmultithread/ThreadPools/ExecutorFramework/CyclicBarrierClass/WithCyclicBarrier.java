package com.learnmultithread.ThreadPools.ExecutorFramework.CyclicBarrierClass;

import java.util.concurrent.*;

public class WithCyclicBarrier {
    public static void main(String[] args) throws InterruptedException {

        int numberOfServices = 3;
        ExecutorService executorService = Executors.newFixedThreadPool(numberOfServices);

        CyclicBarrier barrier = new CyclicBarrier(numberOfServices);
        // Or it does something once all barrier completed
        // new CyclicBarrier(numberOfServices, new Runnable(){
        //
            // run(){
            //  sout
            // }
        // }

        executorService.submit(new DependentService(barrier));

        System.out.println(barrier.getNumberWaiting());
        executorService.submit(new DependentService(barrier));
        executorService.submit(new DependentService(barrier));

        System.out.println("Main");
        executorService.shutdown();

        barrier.reset();
    }
}

class DependentService implements Callable<String> {

    private final CyclicBarrier barrier;

    DependentService(CyclicBarrier barrier) {
        this.barrier = barrier;
    }

    @Override
    public String call() throws Exception{
        System.out.println(Thread.currentThread().getName() + " service started.");
        Thread.sleep(1000);
        System.out.println(Thread.currentThread().getName() + " is waiting at the barrier.");
        barrier.await();
        return "ok";
    }
}