package com.learnjava.innerClasses.StaticNestedClass;

public class Test {

    public static void main(String[] args) {
        Computer computer = new Computer("Hp","abc","xyz");

        // 1. member inner class
        computer.getOs().displayInfo();

        // though multiple instances of computer get created but USB will take memory only once

        // 2. static nested class
        Computer.USB usb = new Computer.USB("TYPE-C");
        Computer.USB usb2 = new Computer.USB("TYPE-C");



    }
}
