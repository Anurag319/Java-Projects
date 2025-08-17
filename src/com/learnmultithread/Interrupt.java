package com.learnmultithread;

public class Interrupt extends Thread{

    @Override
    public void run() {
        try {
            Thread.sleep(1000);
            System.out.println("Thread is Running......");
        } catch (InterruptedException e) {
            System.out.println("Thread interrupted: " + e);
        }
    }

    public static void main(String[] args) {
        Interrupt t1 = new Interrupt();
        t1.start();
        t1.interrupt();

    }
}
