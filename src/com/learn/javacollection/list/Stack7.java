package com.learn.javacollection.list;

import java.util.Stack; // extends vector

public class Stack7 {

    // synchronised and thread safe
    public static void main(String[] args) {
        Stack<Integer> stack = new Stack<>();

        stack.push(1);
        stack.push(2);
        stack.push(3);
        stack.push(4);

        Integer removedElement = stack.pop(); // remove and return element

        System.out.println(removedElement);
        System.out.println(stack.peek());

        System.out.println(stack.isEmpty());

        System.out.println(stack.size());

        // stack has methods of vector as stack extends vector, so stack can insert element at index and remove as well

        int search = stack.search(1);
        System.out.println(search);

        // Stack can be implemented using linkedList

//      addLast - push
//      getLast - peek
//      removeLast - pop
//      isEmpty(), size(), clear()

    }
}
