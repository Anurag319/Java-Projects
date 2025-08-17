package com.learnjava.Encapsulation;

public class Main {

    public static void main(String[] args) {

        Student student = new Student();

//        student.age = 12; // age can not access now
        student.name = "Rahul";
        student.rollNumber = 10;

        // No boundation - age can be set negative

        student.setAge(10);


        BankAccount bank = new BankAccount();

        bank.deposit(-10);
        bank.withdraw(100);
        bank.deposit(20);
        bank.withdraw(18);
        System.out.println(bank.getBalance());
    }
}
