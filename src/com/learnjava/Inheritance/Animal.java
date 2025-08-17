package com.learnjava.Inheritance;

public class Animal {

    String name;
    int age;
    boolean hasSuperPowers;


    public Animal(){
        hasSuperPowers = false;
        System.out.println("Animal constructor called");
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void makeSound(){
        System.out.println("Animal sound");
    }
}
