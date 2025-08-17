package com.learnjava;

public class Arrays {
    public static void main(String[] args) {

        // type[] variableName

        int[] integerArray = new int[10]; // (integerArray - stack, new int[10] - heap)

        for(int i=0;i<integerArray.length;i++){ // length is the property
            System.out.println(integerArray[i]);
        }

        String a = "Vipul";


        int []arr1 = {1,2,3,4};
        int []arr2 = {1,2,3,4};

        System.out.println(arr1);
        System.out.println(arr2);


        for(int i : arr1){
            System.out.println(i);
        }


        // reverse print array
        int arr[] = {1,2,3,4,5,6,7,8};

        for(int i=arr.length-1;i>=0;i--){
            System.out.println(arr[i]);
        }


        // 2D-Array

        int [][] arr3 = new int[3][3];

        int matrix[][] = {
                {1,2,3},
                {4,5,6},
                {7,8,9}
        };


        // Jagged array - array of different length arrays

        int [][] arr4 = new int[3][2];
    }
}
