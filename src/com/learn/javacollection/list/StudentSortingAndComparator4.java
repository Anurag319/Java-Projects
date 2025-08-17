package com.learn.javacollection.list;

import java.util.*;


//1. sort using collection class
//2. sort using implementation class
//3. sort using lambda expressions

class Student{

    private String name;
    private double gpa;

    public Student(String name, double gpa){
        this.name = name;
        this.gpa = gpa;
    }

    public String getName() {return name;}
    public double getGpa() {return gpa;}
}

public class StudentSortingAndComparator4 {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();

        students.add(new Student("Alice", 3.5));
        students.add(new Student("Henry", 3.7));
        students.add(new Student("Bob", 3.7));
        students.add(new Student("Charles", 3.9));

        //students.sort(null); // won't work, to sort on name or gpa

        // sort in descending order of gpa --> o2 - o1, to get positive
//        students.sort((o1,o2) -> (int)(o2.getGpa()-o1.getGpa())); // won't work -> will always give 0

        // sort in descending order of gpa
//        students.sort((o1, o2) -> {
//            if(o2.getGpa()- o1.getGpa()>0) {
//                return 1;
//            } else if(o2.getGpa()-o1.getGpa()<0){
//                return -1;
//            }else{
//                return 0;
//            }
//        });

        // second way
//        Comparator<Student> comparator = Comparator.comparing(Student::getGpa); // :: - method reference
//
//        Comparator<Student> comparator = Comparator.comparing(Student::getGpa).reversed() // for descending order
//
//        Comparator<Student> comparator = Comparator.comparing(Student::getGpa).reversed().thenComparing(Student::getName);
//        students.sort(comparator); // sort in ascending order of gpa

        // if score clashes, sort on ascending order of name

        students.sort((o1, o2) -> {
            if(o2.getGpa()- o1.getGpa()>0) {
                return 1;
            } else if(o2.getGpa()-o1.getGpa()<0){
                return -1;
            }else{
                return o1.getName().compareTo(o2.getName()); // will return -ve in case o1 comes first
            }
        });

        for(Student s : students){
            System.out.println(s.getName() + ": " + s.getGpa());
        }
    }
}
