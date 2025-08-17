package com.learn.javacollection.list;

import java.lang.reflect.Field;
import java.util.ArrayList;

// List - java.util.List
// 1. ArrayList - can grow and shrink
// Default capacity - 10 (size of array inside arrayList)
// can grow by 1.5 times when size exceeds
// when resizing, all elements of old array are copied to new array
// check capacity -> resize if necessary -> add the element

public class ArrayListClass {

    public static void main(String[] args) throws NoSuchFieldException, IllegalAccessException {
        int[] arr = new int[10]; // fixed size

//        ArrayList<Integer> arrayList = new ArrayList<Integer>(); Before Java 7
        ArrayList<Integer> list = new ArrayList();
        list.add(1);
        list.add(2);
        list.add(3);

        System.out.println(list.get(1));
        System.out.println(list.size());

        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i));
        }

//        for(int x : list){
//            System.out.println(x);
//        }

        System.out.println(list.contains(2));
        System.out.println(list.contains(20));

        list.remove(0); // It will remove 2nd index value

        list.add(2,15); // It will insert between the values

        list.set(1,10); // It will replace the value at the 1st index

        for(int i=0;i<list.size();i++){
            System.out.println(list.get(i));
        }

        // Resizing is an overhead,so if we know what size it is  going to be, declare size
        ArrayList<Integer> list1 = new ArrayList<>(4); // size of internal array, no need to resize till
        // 11 size

        // No method to print capacity

        // Jugaad using reflection

        list1.add(1);
        list1.add(1);
        list1.add(1);
        list1.add(1);
        list1.add(1); // before adding capacity = 4, after adding capacity = 6

        Field field = ArrayList.class.getDeclaredField("elementData");
        field.setAccessible(true); // allow accessing private members

        Object[] elementData = (Object[]) field.get(list1);
        System.out.println("ArrayList capacity " + elementData.length);

        // On remove it doesn't resize capacity
        list1.remove(2);

        elementData = (Object[]) field.get(list1);
        System.out.println("ArrayList capacity " + elementData.length);

        list1.trimToSize();

        elementData = (Object[]) field.get(list1);
        System.out.println("ArrayList capacity " + elementData.length);
    }
}
