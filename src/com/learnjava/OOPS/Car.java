package com.learnjava.OOPS;

public class Car {

    String color;
    String brand;
    String model;
    int year;
    int speed; // to access them use getters and setters, make this fields private , using methods leads to encapsulation(data hides)

    // behaviours
    public void accelerate(int increment){
        speed += increment;
    }

    public void brake(int decrement){
        speed -= decrement;
    }

}
