package com.learnjava.Final;

public class Car {

    private final int speedLimit;

    public Car(){
        speedLimit = 200;
    }

    public int getSpeedLimit() {
        return speedLimit;
    }

    public final void airBags(){
        System.out.println("4 Bags");
    }
}
