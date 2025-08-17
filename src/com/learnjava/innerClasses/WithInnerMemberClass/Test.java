package com.learnjava.innerClasses.WithInnerMemberClass;

public class Test {


    public static void main(String[] args) {
        Car car = new Car("Tata safari");

        // inner class is behaving as member of outer class `
        Car.Engine engine = car.new Engine();

        engine.start();
        engine.stop();

        // Lot of efforts without inner member class


    }
}
