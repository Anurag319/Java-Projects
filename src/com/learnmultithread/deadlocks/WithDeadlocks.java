package com.learnmultithread.deadlocks;


// Deadlocks occur when 4 conditions met simultaneously
//1. Mutual Exclusion : only one thread can access a resource at a time
// 2. Hold and wait: A thread holding at least one resource is waiting to acquire additional resource
// 3. No preemption: Resources can not be forcibly taken from threads holding them
// 4. Circular wait : a set of threads is waiting for each other in a circular chain

class Pen{

    public synchronized void writeWithPenAndPaper(Paper paper){
        System.out.println(Thread.currentThread().getName()  + " is using pen " + this + " and trying to use paper " + paper.getClass());
        paper.finishWriting();
    }

    public synchronized void finishWriting(){
        System.out.println(Thread.currentThread().getName() + " finished using pen " + this);
    }
}


class Paper{

    public synchronized void writeWithPaperAndPen(Pen pen){
        System.out.println(Thread.currentThread().getName() + " is using paper " + this + " and trying to use pen " + pen.getClass());
        pen.finishWriting();
    }

    public synchronized void finishWriting(){
        System.out.println(Thread.currentThread().getName() + " finished using paper " + this);
    }
}

class Task1 implements Runnable{

    private final Pen pen;
    private final Paper paper;

    public Task1(Pen pen, Paper paper){
        this.pen = pen;
        this.paper = paper;
    }

    @Override
    public void run(){
        pen.writeWithPenAndPaper(paper);
    }
}

class Task2 implements Runnable{

    private final Pen pen;
    private final Paper paper;

    public Task2(Pen pen, Paper paper){
        this.pen = pen;
        this.paper = paper;
    }

    @Override
    public void run(){
        paper.writeWithPaperAndPen(pen);
    }
}


// This is deadlock as thread1 ---> pen ---> writeWithPenAndPaper(acquired by thread 1 intrinsic lock(synchronized))  ---> paper (pen trying to use paper)
// thread2 ---> paper2 ---> writeWithPaperAndPen(acquired by thread2 intrinsic lock(synchronized))  ---> pen (paper trying to use paper)
// so both class are already looking each other to release lock and they can acquire required resource, this is deadlock
public class WithDeadlocks {

    public static void main(String[] args) {
        Pen pen = new Pen();
        Paper paper = new Paper();

        Thread thread1 = new Thread(new Task1(pen, paper), "Thread-1");
        Thread thread2 = new Thread(new Task2(pen, paper), "Thread-2");

        thread1.start();
        thread2.start();
    }
}
