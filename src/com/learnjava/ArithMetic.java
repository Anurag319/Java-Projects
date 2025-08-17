package com.learnjava;

public class ArithMetic{

    public static void main(String[] args) {

        // substract multiply modulus

        int a = 5;
        double c = a + 11.4;
        System.out.println(c);


        float d = 12.2f;
        long e = 23734;
        float v = d + e;

        System.out.println(v);

        // ----------------------------------------------


        int f = 43567899;

        long i = f * 23456L; // one integer need to be long

        System.out.println(i);

        // ----------------------------------------------

        double a1 = 10;
        int b1 = 3;

        double quotient = a1/b1; //(to reduce precision, use float)

        System.out.println(quotient);

        // ----------------------------------------------

        // *, %, / have save precedence

        byte a3 = 10;
        a3 = (byte) (a3 + 5);

        System.out.println(a3);

        a3 += 10; // Compound assignment operator does implicit casting (it has hidden does automatically)fg
    }
}

