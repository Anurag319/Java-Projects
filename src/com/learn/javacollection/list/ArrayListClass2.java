package com.learn.javacollection.list;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class ArrayListClass2 {

    public static void main(String[] args) {

        // 1.
        List<String> list = new ArrayList<>();
        System.out.println(list.getClass().getName());

        // 2. - Not able to extend but able to set
        List<String> list1 = Arrays.asList("Monday","Tuesday");
        list1.set(1,"Wednesday");
        System.out.println(list1.getClass().getName());

        // 3.
        String[] array = {"Apple","Banana","Mango"};
        List<String> list2 = Arrays.asList(array);
        System.out.println(list1.getClass().getName());

        // 4. same as 2 but can not be even set
        List<Integer> list3 = List.of(1,2,3,4);
//        list3.set(2,20); // not possible

        //5. to make 2 modifiable
        List<String> list4 = new ArrayList<>(list1);
        list4.add("Grapes");
        System.out.println(list4.getClass().getName());

        // Add methods in List

        List<Integer> list5 = new ArrayList<>();
        list5.add(1);
        list5.add(2);
        list5.add(3);
        list5.add(4);

        List<Integer> list6 = List.of(4,5,6,7);

        list5.addAll(list6);

        System.out.println(list5);

        // Remove

        list5.remove(2); // this helps in removing value at index 2

        list5.remove(Integer.valueOf(1)); // call object method to remove first occurence of 1

        // List to array

        Object[] array2 = list5.toArray();
        Integer[] array3 = list5.toArray(new Integer[0]);
    }
}
