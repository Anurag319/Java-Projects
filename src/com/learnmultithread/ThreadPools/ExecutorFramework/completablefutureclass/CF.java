package com.learnmultithread.ThreadPools.ExecutorFramework.completablefutureclass;

import java.util.concurrent.*;

public class CF {


    public static void main(String[] args) {
        // 1. it just get fires and main method doesn't wait
        // helps in running asynchronous task

        CompletableFuture<String> completableFuture = CompletableFuture.supplyAsync(()->{
           try {
               Thread.sleep(5000);
               System.out.println("Worker");
           } catch(Exception e){

           }
           return "Ok";
        });

        String s = null;
        System.out.println("Main");

        // 2. We can also wait using completableFuture.get

        // 3. getNow("no"), returns default if value is absent

        // 4. completableFuture.allOf(f1,f2); - returns new completableFuture<Void> after waiting for all tasks

        // 5. f.join - it uses to wait for all threads and block main thread

        // 6. Also can be write as to make it return value

        try {
            String f1 = CompletableFuture.supplyAsync(()->{
                try {
                    Thread.sleep(5000);
                    System.out.println("Worker");
                } catch(Exception e){

                }
                return "Ok";
            }).get();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        // 7. thenApply

        CompletableFuture<String> f2 = CompletableFuture.supplyAsync(()->{
            try {
                Thread.sleep(5000);
                System.out.println("Worker");
            } catch(Exception e){

            }
            return "Ok";
        }).thenApply(x -> x + x);

        try {
            System.out.println(f2.get());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        // 8. orTimeout

        CompletableFuture<String> f3 = CompletableFuture.supplyAsync(()->{
            try {
                Thread.sleep(5000);
                System.out.println("Worker");
            } catch(Exception e){

            }
            return "Ok";
        }).orTimeout(1, TimeUnit.SECONDS).exceptionally(s1->"Timeout occured");

        try {
            System.out.println(f3.get());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        // 9. Manually manage

        Executor executor = Executors.newFixedThreadPool(3);
        CompletableFuture<String> f4 = CompletableFuture.supplyAsync(()->{
            try {
                Thread.sleep(5000);
                System.out.println("Worker");
            } catch(Exception e){

            }
            return "Ok";
        }, executor).orTimeout(1, TimeUnit.SECONDS).exceptionally(s1->"Timeout occured");
        try {
            System.out.println(f4.get());
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
    }
}
