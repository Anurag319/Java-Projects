package com.learn.javacollection.list;


// It is synchronised and hence slower than list
// Recommended in multithreaded env, not in single threaded env

// Dynamic array, synchronized, legacy class, resizing mechanism, random access

import java.util.LinkedList;
import java.util.Vector;

public class Vector6 {

    public static void main(String[] args) {
        Vector<Integer> vector = new Vector<>(12, 5);

        System.out.println(vector.capacity());

        // vector resizes by double - 2x (In arrayList - 1.5x)
        // It is configurable - with help of capacityIncrement
        // as size crosses 12, it becomes 17

        // 4 constructor
//        vector()
//        vector(int initialCapcity)
//        vector(int initialCapacity, int capcityIncrement)
//        vector(Collection<? Extends E> c)

        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);

        Vector<Integer> vector1 = new Vector<>(linkedList);

        System.out.println(vector1);

        // Methods
        // add(), get(), set(), remove(), size(), isEmpty(), contains(), clear()

    }
}
