package com.learnmultithread.ThreadPools.ExecutorFramework.Countdownlatch;

import java.util.concurrent.*;

public class WithoutCountdownlatch {


    public static void main(String[] args) throws ExecutionException, InterruptedException {

        ExecutorService executorService = Executors.newFixedThreadPool(3);
        Future<String> future1 = executorService.submit(new DependentService());
        Future<String> future2 = executorService.submit(new DependentService());
        Future<String> future3 = executorService.submit(new DependentService());

        future1.get();
        future2.get();
        future3.get();

        // Main thread is waiting for all tasks to get finished using .get(), amd if numbers are high then things can get
        // complicated
        System.out.println("All dependent services finished. Starting main service...");
        executorService.shutdown();
    }
}


class DependentService implements Callable<String>{

    @Override
    public String call() throws Exception{
        System.out.println(Thread.currentThread().getName() + " service started. ");
        Thread.sleep(2000);
        return "Ok";
    }
}