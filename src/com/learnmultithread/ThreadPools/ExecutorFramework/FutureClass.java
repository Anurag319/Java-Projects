package com.learnmultithread.ThreadPools.ExecutorFramework;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.*;



// 12. Future methods
//f.get();
//f.isDone();
//f.isCancelled();
//f.get(time);

public class FutureClass {

    public static void main(String[] args) {
        ExecutorService executorService = Executors.newSingleThreadExecutor();
        // 1. It will not return anything until wait
        java.util.concurrent.Future<Integer> future = executorService.submit(() -> 42);
        try {
            System.out.println(future.get()); // 2. It waits for future to complete
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }

        if(future.isDone()){
            System.out.println("Task is done");
        }
        executorService.shutdown();

        // 3. This is not working
        // Runnable runnable = () -> "Hello";

        // 4. But Future<String> future = executorService.submit(runnable) works
        // 5. why?
        // Because here runnable is not Runnable but a Callable interface that has also only one method but that return value

//        Callable<String> callable = () -> "Hello";
//
//        Future<String> future1= executorService.submit(callable);
//        future1.get();

        // 6. Runnable vs Callable

//        Runnable doesn't return, Callable has return value
//        Runnable has run() method, Callable has call() method
//        Runnable doesn't throw exception, whereas Callable do

        // 7. 3rd implementation of .submit()

        // on successful completion of the task, returns a result
//        Future<String> future2 = executorService.submit(()-> System.out.println("Hello"),"success");

        // 8. isTerminated

        ExecutorService executorService1 = Executors.newFixedThreadPool(2);
        Future<Integer> submit = executorService1.submit(() -> 1 + 2);
        Integer i = null;
        try {
            i = submit.get();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
        System.out.println("sum is " + i);
        executorService1.shutdown();
        System.out.println(executorService1.isShutdown());
        System.out.println(executorService1.isTerminated());

        // 9. invokeAll()

        ExecutorService executorService2 = Executors.newFixedThreadPool(2);

        Callable callable1 = () -> {
            Thread.sleep(1000);
            System.out.println("Task 1");
            return 1;
        };
        Callable callable2 = () -> {
            Thread.sleep(1000);
            System.out.println("Task 2");
            return 2;
        };
        Callable callable3 = () -> {
            Thread.sleep(1000);
            System.out.println("Task 3");
            return 3;
        };



        List<Callable<Integer>> list = Arrays.asList(callable1,callable2,callable3);

        //executorService2.invokeAll(); // returns collection of future and block main thread until all tasks complete

        List<Future<Integer>> futures = null; //OR
        try {
            futures = executorService2.invokeAll(list);
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }

        // 10. invokeAll with time
        try {
            futures = executorService2.invokeAll(list, 1, TimeUnit.SECONDS);// returns all which has completed in
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        // one second and leave others

        for(Future<Integer> f: futures){
            try {
                System.out.println(f.get());
            } catch (CancellationException e){

            } catch (InterruptedException e) {

            } catch (ExecutionException e) {

            } catch (Exception e){

            }
        }
//        executorService2.shutdown();

//        11. invokeAny

        Integer i1 = null;
        try {
            i1 = executorService2.invokeAny(list); // returns whichever completed first
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        } catch (ExecutionException e) {
            throw new RuntimeException(e);
        }
        System.out.println(i1);
    }
}
