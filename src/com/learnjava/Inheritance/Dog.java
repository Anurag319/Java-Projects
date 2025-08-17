package com.learnjava.Inheritance;


// Dog inheriting some properties from its parent class
// No multiple inheritance in Java (because all classes inheriting can have same method) - solve using interface
public class Dog extends Animal{


    public Dog(){
        System.out.println("Dog constructor called");
    }

    @Override // annotations
    public void makeSound() {
        System.out.println("Dod sound");
    }


    public void dogMethod(){
        System.out.println("Dog method called");
    }
}
