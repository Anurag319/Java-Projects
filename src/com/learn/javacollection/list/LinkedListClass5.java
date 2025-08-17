package com.learn.javacollection.list;


import java.util.Arrays;
import java.util.LinkedList;

class Node{
    public int value;
    public Node next;
}

//1. Better insertions and deletions
//2. Slower random access

// It can behave as stack and queue
public class LinkedListClass5 {


//    [data][pointer]  -> [data][pointer] ->  [data][pointer]
//    1. Singly linkedlist 2. doubly linked list 3. circular linked list 4. circular doubly linked list


    public static void main(String[] args) {
        Node node1 = new Node();
        Node node2 = new Node();
        node2.value = 10;
        node2.next = null;
        node1.value = 5;
        node1.next = node2;

        LinkedList<Integer> linkedList = new LinkedList<>();
        linkedList.add(1);
        linkedList.add(2);
        linkedList.add(3);
        linkedList.get(2); // O(n)

        linkedList.addLast(4);
        linkedList.addFirst(5);

        // can add at any index as well -o(n)
        linkedList.add(3,7);
        linkedList.getFirst();
        linkedList.getLast();

        System.out.println(linkedList);

        linkedList.remove();
        linkedList.removeFirst();
        linkedList.removeLast();
        System.out.println(linkedList);

        linkedList.removeIf(x -> x%2==0);
        System.out.println(linkedList);

        LinkedList<String> animals = new LinkedList<>(Arrays.asList("Cat","Dog","Elephant"));
        LinkedList<String> animalsToRemove = new LinkedList<>(Arrays.asList("Dog","Lion"));

        animals.removeAll(animalsToRemove);
        System.out.println(animals);
    }
}
