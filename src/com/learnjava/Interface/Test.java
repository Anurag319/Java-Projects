package com.learnjava.Interface;


// Abstract methods - void Eat();
// static constant - int MAX_AGE = 20;
// static methods - only accessible through interface
// default methods - only accessible through concrete class

import com.learnjava.Interface.animals.Animal;
import com.learnjava.Interface.animals.Cat;
import com.learnjava.Interface.animals.Dog;
import com.learnjava.Interface.devices.SmartPhone;

// Multiple inheritance

// A class can extend one abstract class but a class can implement multiple interface

public class Test {

    public static void main(String[] args) {

        Dog dog = new Dog();
        Cat cat = new Cat();
        dog.Eat();

        System.out.println(Dog.MAX_AGE);
        System.out.println(Animal.MAX_AGE);
        Animal.info();

        // can not access static method of interfaces through their concrete classes

        // default methods can only be accessed by concrete class, not byb interface
        dog.run();
        cat.run();


        // Multiple inheritance
        SmartPhone smartPhone = new SmartPhone();
        smartPhone.makeCall("12345678");
        smartPhone.endCall();
        smartPhone.takePhoto();
        smartPhone.recordVideo();
        smartPhone.playMusic();
        smartPhone.stopMusic();
    }
}
