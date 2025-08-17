package com.learnjava;

public class wrapper {

    public static void main(String[] args) {

        int a = 1; // primitive type - value stored in stack

        Integer b = 1; // Object type - value stored in heap

        Integer b1 = Integer.valueOf(1); // due to Autoboxing(done by java) - no need of valueOf

        int c = b.intValue(); // due to autoUnboxing(done by java) - no need of intValue()

        System.out.println(Integer.max(1,2));
        System.out.println(Integer.toBinaryString(100));
        System.out.println(Integer.min(1,2));


        Integer e1 = 1;
        Integer e2 = 1;

        System.out.println(e1==e2);
        System.out.println(e1.equals(e2));

        Integer c1 = 1;
        fun(c1);
        System.out.println(c);
    }

    private static void fun(Integer a){
        a = 2;
    }
}
