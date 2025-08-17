package com.learnjava.Interface.animals;


// Interfaces has abstract methods and static constants only
// Abstract has abstract and regular methods both but interfaces has abstract only
// so interfaces help in achieving multiple inheritances and abstraction

// Since interfaces has no imlementation - can't make its object
// since no implementation - means no constructor

public interface Animal {

    //public abstract void Eatw(); //  These are redundant words (public, abstract)


    // public, static, final are redundant
//    public static final int MAX_AGE = 20;

    int MAX_AGE = 20;

    void Eat();

    void Sleep();

    // Can only be accessed by animal interface only - not by concrete classes
    public static void info(){
        System.out.println("This is an Animal interface");
    }

    // can only be accessed by concrete class - not by interface
    public default void run(){
        System.out.println("Animal is running");
    }
}
