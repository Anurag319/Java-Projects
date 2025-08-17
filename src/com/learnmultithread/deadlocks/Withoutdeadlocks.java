package com.learnmultithread.deadlocks;

class Pen1{

    public synchronized void writeWithPen1AndPaper1(Paper1 Paper1){
        System.out.println(Thread.currentThread().getName()  + " is using Pen1 " + this + " and trying to use Paper1 " + Paper1.getClass());
        Paper1.finishWriting();
    }

    public synchronized void finishWriting(){
        System.out.println(Thread.currentThread().getName() + " finished using Pen1 " + this);
    }
}


class Paper1{

    public synchronized void writeWithPaper1AndPen1(Pen1 Pen1){
        System.out.println(Thread.currentThread().getName() + " is using Paper1 " + this + " and trying to use Pen1 " + Pen1.getClass());
        Pen1.finishWriting();
    }

    public synchronized void finishWriting(){
        System.out.println(Thread.currentThread().getName() + " finished using Paper1 " + this);
    }
}

class Task3 implements Runnable{

    private final Pen1 pen1;
    private final Paper1 paper1;

    public Task3(Pen1 pen1, Paper1 paper1){
        this.pen1 = pen1;
        this.paper1 = paper1;
    }

    @Override
    public void run(){
        pen1.writeWithPen1AndPaper1(paper1);
    }
}

class Task4 implements Runnable{

    private final Pen1 pen1;
    private final Paper1 paper1;

    public Task4(Pen1 pen1, Paper1 paper1){
        this.pen1 = pen1;
        this.paper1 = paper1;
    }

    @Override
    public void run(){
        // If paper wants lock of pen , so paper should request first lock of pen and then proceed to call its method, which
        // will call pen method(since it already has lock of pen), once done it releases
        synchronized (pen1){
            paper1.writeWithPaper1AndPen1(pen1);
        }
    }
}


// This is deadlock as thread1 ---> Pen1 ---> writeWithPen1AndPaper1(acquired by thread 1 intrinsic lock(synchronized))  ---> Paper1 (Pen1 trying to use Paper1)
// thread2 ---> Paper12 ---> writeWithPaper1AndPen1(acquired by thread2 intrinsic lock(synchronized))  ---> Pen1 (Paper1 trying to use Paper1)
// so both class are already looking each other to release lock and they can acquire required resource, this is deadlock
//Now we need to remove this condition
// thread1 ---> take lock of paper1 ---> pen1 ---> writeWithPen1AndPaper1  ---> paper1
public class Withoutdeadlocks {

    public static void main(String[] args) {
        Pen1 Pen1 = new Pen1();
        Paper1 Paper1 = new Paper1();

        Thread thread1 = new Thread(new Task3(Pen1, Paper1), "Thread-1");
        Thread thread2 = new Thread(new Task4(Pen1, Paper1), "Thread-2");

        thread1.start();
        thread2.start();
    }
}
