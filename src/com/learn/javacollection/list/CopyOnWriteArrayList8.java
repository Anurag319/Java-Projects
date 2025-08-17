package com.learn.javacollection.list;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class CopyOnWriteArrayList8 {

    public static void main(String[] args) {
        CopyOnWriteArrayList<Integer> list = new CopyOnWriteArrayList<>();

        // "Copy on Write" means that whenever a write operation like adding or removing an element instead of
        // directly modifying the existing list, a new copy of the list is created, and the modification is
        // applied to that copy
        // This ensures that other threads reading the list while it's being modified are unaffected

        // Read Operations : Fast and direct, since they happen on a stable list without interference from modifications.
        // Write Operations: A new copy of that list is created for every modification.
        // The reference to the list is then updated so that subsequent reads use this new list.

        // while iterating a stable list, if size changes during iteration, it throws error but not in case of
        // CopyOnWriteArrayList

//        List<String> shoppinList = new LinkedList<>(); // throws error
        List<String> shoppinList = new CopyOnWriteArrayList<>();
        shoppinList.add("Milk");
        shoppinList.add("Eggs");
        shoppinList.add("Bread");
        System.out.println("Initial Shopping list: " + shoppinList);

        for(String item : shoppinList){
            System.out.println(item);

            if(item.equals("Eggs")){
                shoppinList.add("Butter");
                System.out.println("Added Butter while reading");
            }
        }

        System.out.println("Updated Shopping list: " + shoppinList);

    }
}
