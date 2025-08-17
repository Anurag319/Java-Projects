package com.learnjava.Polymorphism;


// Polymorphism - many forms
public class Main {

    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println(c.add(1,2)); // Compile-time polymorphism (method overloading)
        System.out.println(c.add(1,2,3));
        System.out.println(c.add(5.5,6.7));


        // Run time polymorphism / dynamic method dispatch / upcasting

        //  Inheritance is runtime polymorphism (method overriding)
        // Animal dog = new Dog();

        // Downcasting

        //Animal dog = new Dog();

        //Dog myDog = (Dog)dog;// Downcasting
    }
}
