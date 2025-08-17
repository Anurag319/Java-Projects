package com.learnjava.Static;


// The static method can not use non-static data member or call non-static method directly
// this and super cannot be used in static context
// static variables are initialised first without instantiating class

// there is static block

// Uses -

//1. Frequently used method can put in utils class - strings.trimspaceanduppercase
//2. Use for singleton pattern

public class Main {


    public static int count = 0;
    public static void main(String[] args) {

    }

    static {
        System.out.println("Hello");
        // make database connection
    }
}
