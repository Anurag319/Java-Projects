package com.learnjava.innerClasses.AnonymousInnerClass;

public class Test {

    public static void main(String[] args) {
        ShoppingCart shoppingCart = new ShoppingCart(2000);

        // need a class that implement payment interface

        CreditCard creditCard = new CreditCard("3232");
        shoppingCart.processPayment(creditCard);

        // To process a payment, i needed to create a seperate class- creditCard
        // But to avoid creating this class explicity, i want to created class on the fly

        // we are passing a class that implements payment interface - anonymous inner class
        // when we need to implement the interface without creating the class
        shoppingCart.processPayment(new Payment() {
            @Override
            public void pay(double amount) {
                System.out.println("Paid "+ amount + "using credit card.");
            }
        });

        shoppingCart.processPayment(new Payment() {
            @Override
            public void pay(double amount) {
                System.out.println("Paid "+ amount + "using paypal card.");
            }
        });
    }
}
