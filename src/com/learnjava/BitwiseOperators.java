package com.learnjava;

public class BitwiseOperators{
    public static void main(String[] args) {

        // operands --> byte short int long

        // and, or, xor, not(~), left shift, right shift, unsigned right shift

        int a = 5;
        int c = a >> 2;

        // in unsigned right shift, it left leftmost with 1

//        int a1 = 5555555;
        int a1 = -5;
        System.out.println(Integer.toBinaryString(a1));

        int c1 = a1 >>> 2; // leaves 0 in all case

        System.out.println(c1);
        System.out.println(Integer.toBinaryString(c1));

        int d1 = a1 >> 2; // leaves 1 if number < 0, else leaves 0
        System.out.println(d1);
        System.out.println(Integer.toBinaryString(d1));

    }
}
