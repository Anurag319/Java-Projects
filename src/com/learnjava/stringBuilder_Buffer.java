package com.learnjava;

public class stringBuilder_Buffer {


    public static void main(String[] args) throws InterruptedException {
        String s1 = "Hello"; // it assigns to variable

        s1 = s1 + "Hello"; // create new string and then reassign to s1 - poor performance

        StringBuilder sb = new StringBuilder();

        sb.append("Hello");
        sb.insert(1,"Java");
        sb.replace(1,3,"World");

        sb.delete(1,4);
        sb.reverse();
        sb.charAt(0);
        sb.length();
        sb.substring(1,4);

        // default size of 16, as size grows, reassign to new string and doubles the size
        // mutable and method chaining
        // not thread safe


        Task t1 = new Task(sb);
        Task t2 = new Task(sb);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final length: " + sb.length()); // gives wrong length

        // StringBuffer gives correct result - here as it is slow but thread safe
    }
}


class Task extends Thread{
    private StringBuilder sb;

    public Task(StringBuilder sb){
        this.sb = sb;
    }

    public void run(){
        for(int i=0;i<1000;i++){
            sb.append("a");
        }
    }
}