package com.learnjava;

import java.util.Locale;

public class PrintlnvsPrintfvsPrint {

    public static void main(String[] args) {

        int a = 1;
        int b = 2;
        String c = "Sum";

        System.out.println(a + b + c);
        System.out.println(c + a + b);
        System.out.println(c + (a + b));
        System.out.println(c + ": " + (a + b));

        // print & print has no new line character

        System.out.println(c + ": " + (a + b) + "\n");

        System.out.printf("%s of %d & %d: %d",c,a,b,a+b); // %s and %d are placeHolders

        // for %f specifiers - it will print 6 digits after decimal

        char d = 'd';
        float e = 1.2f;

        System.out.printf("%c %.2f",d,e);

        // %e - used for exponential format

        System.out.printf("%e",e);

        // printf uses Locale
        double number = 1234567.89;

        System.out.printf("Default locale: %,.2f%n", number); // Default locale
        System.out.printf(Locale.US, "US Locale: %,.2f%n", number); // US locale
        System.out.printf(Locale.GERMANY, "Germany Locale: %,.2f%n", number); // US locale
    }
}
