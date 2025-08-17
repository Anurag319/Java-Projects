package com.learnjava;

public class JavaString {
    public static void main(String[] args) {

        String x = "Ram"; // at string pool
        String a = new String(x); // at Heap storage
        String b = new String(x); // at Heap storage

        String c = "Ram";
        String d = "Ram";


        System.out.println(a == b);
        System.out.println(c == d);


        // 11. String methods

        String name = "Ram Singhania";
        String name2 = "Ram";
        int length = name.length();

        System.out.println(length);

        char c1 = name.charAt(2);
        System.out.println(c1);

        System.out.println(name.equals(name2)); // == checks reference, equals check values
        System.out.println(name.equalsIgnoreCase(name2));

        String str1 = "remote";
        String str2 = "car";

        int i = str1.compareTo(str2); // compare lexiographically and returns str1 - str2
        System.out.println(i);

        str1.compareToIgnoreCase(str2);

        name.substring(5,8); // return letter 5 to 8 exclusive

        name.toLowerCase();
        name.toUpperCase();
        name.trim();

        name.replace("Upadhyay", "Singh");

        name.contains("Anur");

        name.startsWith("An");

        name.endsWith("ag");

        str1.isEmpty(); //  "  "
        str1.isBlank(); // ""

        name.lastIndexOf(3);

        int a2= 10;
        String s = String.valueOf(a2);
        System.out.println(s);

        String formattedStr = String.format("My name is %s and I am %d years old", "John", 22);
        System.out.println(formattedStr);


        name.substring(2,3);
        name.subSequence(2,4);
    }
}
