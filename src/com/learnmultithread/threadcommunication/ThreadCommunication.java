package com.learnmultithread.threadcommunication;

class SharedResource {

    private int data;
    private boolean hasData;

    public synchronized void produce(int value) throws InterruptedException {
        while(hasData){
            try{
                wait();
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }
        data = value;
        Thread.sleep(1000);
        hasData = true;
        System.out.println("Produced: " + value);
        notify(); // notify to the threads that are trying to access same resources
        // use notifyAll if more than 1 threads are waiting (Example 1 producer, multiple consumer)
    }


    public synchronized int consume(){
        while (!hasData){
            try{
                wait();
            }catch (InterruptedException e){
                Thread.currentThread().interrupt();
            }
        }

        hasData = false;
        System.out.println("Consumed: " + data);
        notify();
        return data;
    }
}


class Producer implements Runnable{
    private SharedResource resource;

    public Producer(SharedResource resource){
        this.resource = resource;
    }

    @Override
    public void run(){
        for(int i=0;i<10;i++){
            try {
                resource.produce(i);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}


class Consumer implements Runnable{
    private SharedResource resource;

    public Consumer(SharedResource resource){
        this.resource = resource;
    }

    @Override
    public void run(){
        for(int i=0;i<10;i++){
            resource.consume();
        }
    }
}



// Thread safe - when multiple resources are trying to access resource, this does not give unwanted behaviour
public class ThreadCommunication{

    public static void main(String[] args) {
        SharedResource resource = new SharedResource();
        Producer producer = new Producer(resource);
        Consumer consumer = new Consumer(resource);

        Thread producerThread = new Thread(producer);
        Thread consumerThread = new Thread(consumer);

        producerThread .start();
        consumerThread.start();
    }
}