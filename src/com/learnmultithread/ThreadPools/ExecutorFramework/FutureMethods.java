package com.learnmultithread.ThreadPools.ExecutorFramework;

import java.util.concurrent.*;

// Future methods
//f.get();
//f.isDone();
//f.isCancelled();
//f.get(time);
public class FutureMethods {

    public static void main(String[] args) {

        ExecutorService executorService = Executors.newSingleThreadExecutor();
        Future<Integer> future = executorService.submit(() -> {
           try {
               Thread.sleep(2000);
           }catch (InterruptedException e){
               System.out.println("Exception occured: " + e);
           }
           System.out.println("Hello");
           return 42;
        });

        Integer i = null;
        try{
            // 1. get();

            // 2. get(TIMEOUT)

            i = future.get(1, TimeUnit.SECONDS);
            System.out.println(future.isDone());
            System.out.println(i);
        }catch (TimeoutException | InterruptedException | ExecutionException e){
            System.out.println("Exception occured: " + e);
        }

        // 3. cancel & isCancelled

         //it tries to cancel the task if running or completed
//        future.cancel(true);

        // 4. What if cancel == true

        future.cancel(false);

        // In case of cancel = false, this will return true, but the thread already running will not be interrupted
        // Exception occured: java.util.concurrent.TimeoutException
        //true
        //true
        //Hello
        System.out.println(future.isCancelled());
        System.out.println(future.isDone());


        executorService.shutdown();
    }
}
