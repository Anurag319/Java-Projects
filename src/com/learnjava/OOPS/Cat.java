package com.learnjava.OOPS;

public class Cat extends Animal{
    String breed;

    @Override
    public void MakeSound() {
        super.MakeSound();
        System.out.println("Cat sound");
    }
}
