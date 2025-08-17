package com.learnjava.AccessModifiers.Main;

import com.learnjava.AccessModifiers.School.Student;


// class can be public or default
public class Main {

    // public - anyWhere
    // private - accessible to class level only - Singleton pattern
    // Default - can be accessible in same package only
    // protected - (accessible to current package) + in other package for class which extends that class
    public static void main(String[] args) {
        Student student = new Student();
    }
}
