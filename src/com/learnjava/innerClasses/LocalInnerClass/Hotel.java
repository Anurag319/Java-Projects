package com.learnjava.innerClasses.LocalInnerClass;

public class Hotel {
    private String name;
    private int totalRooms;
    private int reservedRooms;

    public Hotel( String name, int totalRooms, int reservedRooms) {
        this.reservedRooms = reservedRooms;
        this.totalRooms = totalRooms;
        this.name = name;
    }

    public void reserveRooms(String guestName,int numofRooms){

        // Local Inner class - local to this method
        // this is able to access enclosing object fields
        class ReservationValidator{

            boolean Validate(){
                if(guestName == null || guestName.isBlank()){
                    System.out.println("Guest name can not be empty");
                    return false;
                }
                if(numofRooms < 0){
                    System.out.println("Number of rooms should be positive");
                    return false;
                }
                if(reservedRooms + numofRooms > totalRooms){
                    System.out.println("Not enough rooms available");
                    return false;
                }
                return true;
            }
        }

        ReservationValidator validator = new ReservationValidator();

        if(validator.Validate()){
            reservedRooms += numofRooms;
            System.out.println("Reservation confirmed for " + guestName + " for " + numofRooms + " rooms");
        }else{
            System.out.println("Reservation failed");
        }
    }
}
