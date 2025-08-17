package com.learnmultithread.LambdaExpressions;



// interface  - that gas single access method are called as functional interface means there will be only one method that
// won't have body
// interface can have static methods, default methods, abstract methods
public class LambdaExpression {

    public static void main(String[] args) {

        // lambda expression , since it has only one abstract method run() so this anonymous function calls its anyway
        // or implements it anyway
        Runnable runnable = () -> System.out.println("Hello");
        Thread t1 = new Thread(runnable);
        t1.start();
    }
}
