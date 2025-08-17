package com.learnjava;

public class Recursion {

    public static void main(String[] args) {
        System.out.println(factorial(5));
        System.out.println(fact(5));
    }

    public static int factorial(int n){
        int res = 1;
        for(int i=1;i<=n;i++){
            res = res*i;
        }
        return res;
    }

    public static int fact(int n){
        if(n == 1) return 1;
        return n * fact(n-1);
    }

    // call stack


//    fact(1)
//    .....
//    fact(4)
//    fact(5)
//    main()
}
