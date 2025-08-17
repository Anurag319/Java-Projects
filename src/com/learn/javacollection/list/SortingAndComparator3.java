package com.learn.javacollection.list;

import java.util.*;

class StringLengthComparator implements Comparator<String>{

    @Override
    public int compare(String o1, String o2){
        return o1.length() - o2.length(); // [date, apple, banana] - sorts ascending
    }

    // suppose in asc 1,2,3,4
    // to get O1 right, it should be positive
}

public class SortingAndComparator3 {
    public static void main(String[] args) {

        List<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(1);
        list.add(1);
        list.add(1);

        Collections.sort(list); // no need [Internally call Compare method]

        list.sort(null); // It takes comparator - which is an interface (default asc - natural order of sorting)

        // Custom sort
        // so create a class, implement comparator interface, use its compare method

        List<String> words = Arrays.asList("banana","apple","date");
        words.sort(new StringLengthComparator());
        System.out.println(words);

        // sort using lambda expression

        words.sort((a,b)-> b.length()-a.length());
    }
}
