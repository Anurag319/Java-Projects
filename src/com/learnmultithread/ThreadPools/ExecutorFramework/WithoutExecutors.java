package com.learnmultithread.ThreadPools.ExecutorFramework;

public class WithoutExecutors {

    public static void main(String[] args) {

        long startTime = System.currentTimeMillis();
        for (int i=0;i<10;i++){
            System.out.println(factorial(i)); // 9 seconds
        }

        System.out.println("Total time taken: " + (System.currentTimeMillis() - startTime));


        for(int i=1;i<=10;i++){
            int finalI = i;
            Thread thread = new Thread(
                    () -> {
                        long result = factorial(finalI);
                        System.out.println(result);
                    }
            );
            thread.start();
        }
        System.out.println("Total time taken: " + (System.currentTimeMillis() - startTime)); // this will be instant as
        // there is no waiting


        Thread[] threads = new Thread[10];

        for(int i=1;i<=10;i++){
            int finalI = i;
            threads[i-1] = new Thread(
                    () -> {
                        long result = factorial(finalI);
                        System.out.println(result);
                    }
            );
            threads[i-1].start();
        }

        for (Thread thread : threads){
            try {
                thread.join();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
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
