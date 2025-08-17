package com.learnjava.Interface.animals;

public class Cat implements Animal{


    @Override
    public void Eat() {
        System.out.println("Cat Eat");
    }

    @Override
    public void Sleep() {
        System.out.println("Cat sleep");
    }
}
