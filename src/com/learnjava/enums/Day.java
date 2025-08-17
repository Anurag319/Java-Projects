package com.learnjava.enums;

public enum Day {
    SUNDAY("Sunday"),
    MONDAY("Monday"),
    TUESDAY("Tuesday"),
    WEDNESDAY("Wednesday"),
    THURSDAY("Thursday"),
    FRIDAY("Friday"),
    SATURDAY("Saturday");


    private String lower;

    // There is only one private constructor in enum class
    // to implement our own constructor, create in this class

    private Day(String lower){
        System.out.println("Our constructor called");
        this.lower = lower;
    }

    public String getLower(){
        return this.lower;
    }

    public void display(){
        System.out.println("Today is " + this.name());
    }
}
