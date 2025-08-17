package com.learnjava.Abstract;

public abstract class Animal {


    // child class need to define this
    // No point of making this public as it can only be used by classes which extends this class
    // Private is also not allowed as it will be scoped to this package only
    // Protected - this will allow to access this in this package and outside package for classes which extends this class
    public abstract void sayHello(); // abstract method

    public void sleep(){ //concrete methods
        System.out.println("ZZZ...");
    }


}
