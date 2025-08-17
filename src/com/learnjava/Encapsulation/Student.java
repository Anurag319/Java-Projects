package com.learnjava.Encapsulation;

public class Student {

    // properties/fields/instance variable & behaviour
    String name;
    int rollNumber;
    private int age;


    public void setAge(int age) {
        if(age>0) this.age = age;
        else{
            System.out.println("Invalid age");
            this.age = 0;
        }
    }
}
