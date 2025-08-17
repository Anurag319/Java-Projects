package com.learnjava.Overloading;

public class Main {

    public static void main(String[] args) {
        int a[] = {1,2,3,4,5,6,7,8};

        SumOfArray(a);

        int[] b = {1,2,3,4,5};
        SumOfArray(b);
    }

    public static int SumOfArray(int[] arr){
        int sum = 0;

        for(int c : arr){
            sum += c;
        }

        return sum;
    }


    // Overload
    //    1. Same name but diffrent parameters count
    //    2. Same name but different dataType


    // passing string is reference type but it is immutable so creates new string if uses
//    str.ToUpperCase()


    // Variable args


    //sum(1,2,3)
    public static int sum(int ...a){

        int sum = 0;
        for(int i:a){
            sum +=i;
        }
        return sum;
    }
}

