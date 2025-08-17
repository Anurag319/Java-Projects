package com.learnjava;

// Lecture 5
public class DataType {

    public static void main(String[] args) {
        DataType d = new DataType();
        d.dataType();
    }

    public void dataType(){
        // Integer
        // Decimal
        // Char
        // Booleans


        byte age1 = 127; // -128,127
        short age2 = 200; // -32768,32767
        int age3 = 101; // -2147483648,2147483647
        long age4 = 12121212121212L; // -9223372036854775808,9223372036854775807

        System.out.println(Byte.MIN_VALUE);
        System.out.println(Byte.MAX_VALUE);
        System.out.println(Short.MIN_VALUE);
        System.out.println(Short.MAX_VALUE);
        System.out.println(Integer.MIN_VALUE);
        System.out.println(Integer.MAX_VALUE);
        System.out.println(Long.MIN_VALUE);
        System.out.println(Long.MAX_VALUE);


        float mySalary = 1000.111112312546444545f; // Float has 7 digits of precision
        double yourSalary = 1000.111112312546444545; // double has 15 digits of precision

        System.out.println(mySalary); // trimmed to 4 digits
        System.out.println(yourSalary); // trimmed to 13 digits

        mySalary = 10555555555555555555555555555555555500.11123115121f;
        yourSalary = 10555555555555555555555555555555555500.11123115121;

        System.out.println(mySalary); // 1.05555554E37
        System.out.println(yourSalary); // 1.0555555555555556E37

        float floatMin = Float.MIN_VALUE;
        float floatMax = Float.MAX_VALUE;

        System.out.println("Float Minimum Value: " + floatMin); // 1.4E-45
        System.out.println("Float Maximum Value: " + floatMax); // 3.4028235E38

        double doubleMin = Double.MIN_VALUE;
        double doubleMax = Double.MAX_VALUE;

        System.out.println("Double Minimum Value: " + doubleMin); // 4.9E-324
        System.out.println("Double Maximum Value: " + doubleMax); // 1.7976931348623157E308

        // Char

        char initial = 'a';

        System.out.println(initial);
        System.out.println((int)initial);

        System.out.println((int)Character.MIN_VALUE); // 0
        System.out.println((int)Character.MAX_VALUE); // 65535
        System.out.println((char)10084); // prints heart

        char heart = '\u2764';
        System.out.println(heart);


        // ASCII characters value

        for(int i=0;i<=127;i++){
            System.out.println((char)i);
        }


        // widening conversion - means implicit - automatic conversion
        // Narrowing conversion - means explicit - doing it manually for conversion


        long a = Long.MAX_VALUE; // 01111111 11111111 11111111 11111111 11111111 11111111 11111111 11111111
        System.out.println(a);

        int b = (int)a; // 11111111 11111111 11111111 11111111 (2's complement of 1) = -1

//        0000.....1 is actual number1
//        111111111111...0 (invert all numbers)
//        add 1 = 11111....1111


        System.out.println(b);

        System.out.println(Integer.toBinaryString(232));
        System.out.println(Long.toBinaryString(Long.MAX_VALUE));
    }
}
