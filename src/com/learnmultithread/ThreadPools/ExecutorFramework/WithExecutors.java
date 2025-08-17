package com.learnmultithread.ThreadPools.ExecutorFramework;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;

public class WithExecutors {

    public static void main(String[] args) {
        long startTime = System.currentTimeMillis();
        // It extends Executor interface (which lacks submit method and shutdown methods)
        ExecutorService executor = Executors.newFixedThreadPool(7);
        // 4. Executor executor = Executors.newFixedThreadPool
        for(int i=1;i<=10;i++){
            int finalI = i;
//            executor.submit( () -> {
//                long result = factorial(finalI);
//                System.out.println(result);
//            });
            // 5. executor.submit returns future, whereas executorService.submit does not return future
            Future<?> future = executor.submit( () -> {
                long result = factorial(finalI);
                System.out.println(result);
            });
        }
        executor.shutdown(); // 1. main thread doesn't wait for this thread to get shutDown
        // executor.shutdownNow // 2.
        // So to wait for the completion of all statements
        try {
            executor.awaitTermination(1, TimeUnit.SECONDS); // 3.
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        System.out.println("Total time taken: " + (System.currentTimeMillis() - startTime)); // It is also very fast
    }

    public static long factorial(int num){

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        long res = 1;
        for(int i=1;i<=num;i++){
            res *= num;
        }
        return res;
    }
}
