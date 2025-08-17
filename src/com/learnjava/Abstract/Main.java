package com.learnjava.Abstract;

public class Main {


    public static void main(String[] args) {
        Dog dog = new Dog();

        dog.sayHello();

        // new Animal is not allowed as it is abstract

        // new Dog is allowed as it is not abstract

        Animal animal = new Dog();

        animal.sayHello(); // calling sayHello of Dog
    }
}
