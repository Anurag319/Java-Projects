package com.learnjava.exception;

import com.learnjava.AccessModifiers.School.Student;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;

// What are exceptions?
// Handling exceptions
// Hierarchy
// Multiple catch block
// Stake trace

// checked - unchecked exception
// throws
// throw
// finally
// try-with
// custom exception

public class Test {

    public static void main(String[] args) throws FileNotFoundException { // this will let its caller to handle exception

        // Syntax - wrong syntax
        // Logical error - erong business logic
        // runtime error - error at runtime(divide by 0, while executing the program)


        // Exception is an event that disrupts the normal flow of the program. It is an object which is thrown at runtime

        // Every class has toString() method that it extend from Object class
        // public class Test extends Object


        // when exception comes --> arithmeticException --> Exception --> Throwable --> Object


        int[] numerators = {10,20,30,40};
        int[] denominators = {1,2,0,4};

        for(int i=0;i<denominators.length;i++){
//            System.out.println(divide(numerators[i],denominators[i]));
        }
        System.out.println("Good job");

        level1();

        // Unchecked Exception - Not found at compile time - arithmetic exception, null pointer exception, runtime exception
        // Checked exception(checked by exception) - FileNotFoundException

        FileReader fileReader = new FileReader("a.txt"); // add try Catch or aware it caller about exception by putting in
        //method signature

        // THROW -

        try{
            FileReader fileReader2 = new FileReader("a.txt"); // checked exception
        } catch (Exception e) {
            System.out.println("File not found");
            throw new FileNotFoundException();
        }

        // finally - it is the last keyword that executes

        // try-with

        // If try encloses a class that implements autoClosable interface , then try-with closes object for that class
//        try(BufferedReader b = new BufferedReader()){}

        // CUSTOM EXCEPTION

         // see below at end
//        public class InsufficientEcption extends Exception {
//                // constructor
//        }

    }

//    public static int divide(int a,int b){
//        try{
//            Student student = null;
////            student.setId(123);
////            System.out.println(student.getId());
//            return a/b;
//        }catch (ArithmeticException | NullPointerException e) // this is allowed for exception of same hierarchy
//
////        catch (NullPointerException e){
////            System.out.println("Null pointer exception");
////        }catch (ArithmeticException e){
////            System.out.println("Arithmetic exception");
//        }catch (Exception e){ // Throwable can be at place of Exception
//            System.out.println(e);
//        }
//
//        return -1;
//    }

    public static void level1(){
        level2();
    }

    public static void  level2(){
        level3();
    }

    public static void level3(){
        int[] arr = new int[5];
        arr[5] = 10;
    }
}

//
//public class InsufficientException extends  Exception{
//
//    double amount;
//
//    public InsufficientException(double amount){
//        super("What do you want? you don't have enough money"); // this will call toString() method of parent class
//        this.amount = amount;
//    }
//
//    public double getAmount(){
//        return this.amount;
//    }
//}
