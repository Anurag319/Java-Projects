package com.learnjava.Inheritance;

public class Puppy extends Dog{

    public Puppy(){
        System.out.println("Puppy constructor called");
    }

    public void puppyMethod(){
        System.out.println("Puppy method called");
        super.dogMethod();
    }
}
