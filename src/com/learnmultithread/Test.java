package com.learnmultithread;

public class Test extends Thread {

    public Test(String name) {
        super(name);
    }

    public Test(){

    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Hello world");


        // 1. First method
        World world = new World();  // NEW STATE
        world.start(); // 1. start a new thread --->RUNNABLE STATE

        // CPU PICKED - RUNNING

//        for( ; ; ){
//            System.out.println(Thread.currentThread().getName());
//        }

        // THREAD TERMINATED STATE

        // 2. Using implementing runnable interface

        World2 world2 = new World2();
        Thread t1 = new Thread(world2);
        t1.start(); // ---> 2. start a new thread


        System.out.println(t1.getState());

        Test test1 = new Test();
        System.out.println(test1.getState()); // New
        test1.start();
        System.out.println(test1.getState()); // Runnable
        Thread.sleep(100);
        System.out.println(test1.getState()); // Timed_waiting
        test1.join(); // --> 3. Main thread wait for the completion of test1 thread
        System.out.println(test1.getState()); // Terminated


        // 5. SetPriority

        Test l = new Test("Low Priority Thread");
        Test m = new Test("Medium Priority Thread");
        Test n = new Test("High Priority Thread"); // This will end first ( check in logs)

        l.setPriority(Thread.MIN_PRIORITY);
        m.setPriority(Thread.NORM_PRIORITY);
        n.setPriority(Thread.MAX_PRIORITY);

        l.start();
        m.start();
        n.start();

        // 6. Interrupt method - it interrupts the thread, suppose thread is sleeping, it will interrupt and throw exception

//        t1.interrupt();

        // 7. Yield, give chance to all other threads

        // 8. Daemon threads - background thread (like garbage collector)
    }


    @Override
    public void run(){
        System.out.println("RUNNING");
        try{
            Thread.sleep(2000);
        }catch (InterruptedException e){
            System.out.println(e);
        }

        // 4. GetPriority

        for(int i=0;i<5;i++){
            System.out.println(Thread.currentThread().getName() + " - priority: " + Thread.currentThread().getPriority() + " - count: " + i);
            try {
                Thread.sleep(100);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }

}
