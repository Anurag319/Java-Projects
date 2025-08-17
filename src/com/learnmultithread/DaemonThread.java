package com.learnmultithread;

public class DaemonThread extends Thread{


    @Override
    public void run(){
        while (true){
            System.out.println("Hello world");
        }
    }

    public static void main(String[] args) {
        DaemonThread d = new DaemonThread();
        d.setDaemon(true);
        d.start(); // it will be running in background even though main thread is completed

        DaemonThread t1 = new DaemonThread();
        t1.start();
        System.out.println("Main done"); // Main thread is not waiting for daemon thread, it is waiting for user thread to complete
    }
}

