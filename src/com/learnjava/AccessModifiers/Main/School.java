package com.learnjava.AccessModifiers.Main;


// Singleton pattern
public class School {

    private static School instance;

    private School(){

    }

    public static School getInstance(){

        if(instance == null){
            return new School();
        }

        return instance;
    }
}
