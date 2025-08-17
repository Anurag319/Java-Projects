package com.learnjava.Constructor;

public class Student {

    String name;
    int age;
    int rollNumber;


    // Default constructor (it vanished on constructing another constructor)
    public Student(){

    }

    // parameterized constructor
    public Student(int age,String name,int rollNumber){
        this.age = age;
        this.name =name;
        this.rollNumber = rollNumber;
    }
}
