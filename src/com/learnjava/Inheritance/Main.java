package com.learnjava.Inheritance;


// method overriding
// constructor chaining
// super

public class Main {

    public static void main(String[] args) {
        Dog dog = new Dog();
//        dog.name // able to access

        dog.makeSound();

        // Cat cat = new Cat(); // Hierarchical inheritance

        Puppy pup = new Puppy(); // Multilevel inheritance

        System.out.println(pup.hasSuperPowers);

        pup.puppyMethod();
    }
}
