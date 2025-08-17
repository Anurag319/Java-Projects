package com.learnjava.Encapsulation;

public class BankAccount {

    private  long accountNumber;
    private double balance;

    public  void deposit(double amount){

        if(amount>0){
            balance += amount;
            System.out.println("Deposited: "+amount);
        }
        else{
            System.out.println("Invalid deposit amount");
        }
    }

    public void withdraw(double amount){
        if(amount>0 && amount<=balance){
            balance -= amount;
            System.out.println("withdrew: "+amount);
        }else{
            System.out.println("Invalid amount or Insufficient balance");
        }
    }

    public double getBalance(){
        return this.balance;
    }
}
