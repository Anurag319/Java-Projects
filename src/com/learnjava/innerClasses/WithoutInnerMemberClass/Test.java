package com.learnjava.innerClasses.WithoutInnerMemberClass;

public class Test {

    // extra overhead here in compare to withInnerMemberClass flow
    public static void main(String[] args) {
        Car car = new Car("Vitara Brezza");

        Engine engine = new Engine(car);

        engine.start();
        engine.stop();

    }
}
