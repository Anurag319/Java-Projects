package com.learnjava.OOPS;



// Imperative is writinf line by line
// Functional - we can store function in a variable


public class Main {

    public static void main(String[] args) {
        Car car = new Car();

        car.color = "Blue";
        car.brand = "Vitara";
        car.model = "Safari";
        car.year  = 2024;
        car.speed = 40;

        car.accelerate(1);
        System.out.println(car.speed);


        Cat cat = new Cat();
        cat.age = 5; // Encapsulate

        Animal cat2 = new Cat();
        cat2.age = 10;

        cat2.MakeSound(); // Inheritance

        // Hiding of internal complexity - abstraction
    }
}