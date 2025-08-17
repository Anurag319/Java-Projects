package com.learnjava.enums;

public class Test {

    public static void main(String[] args) {
        Day monday = Day.MONDAY;
        int ordinal = monday.ordinal();

        System.out.println(ordinal);
        System.out.println(monday.name());

        Day enumDay = Day.valueOf("MONDAY");
        System.out.println(enumDay);

        Day[] values = Day.values();
        for( Day i : values){
            System.out.println(i);
        }

        monday.display();

        System.out.println(monday.getLower());

        Day d = Day.MONDAY;

        // no need of break in new syntax
//        switch (d){
//            case MONDAY ->{
//                System.out.println("monday");
//            }
//            case TUESDAY ->{
//                System.out.println("tuesday");
//            }
//        }

        String res = switch (d){
            case MONDAY -> "M";
            case TUESDAY -> "T";
            default -> "weekend";
        };

        System.out.println(res);

    }
}


