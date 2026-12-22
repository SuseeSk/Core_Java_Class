package com;

class Calculator {
    // addition -> 2 , 3, 4 based on user
    void add(int a,int b){
        System.out.println("Two Inputs Result : " + (a+b));
    }

    void add(int a,int b,int c){
        System.out.println("Three Inputs Result : " + (a+b+c));
    }

    void add(double a,double b){
        System.out.println("Two Double Values Result : " + (a+b));
    }
}

class Payment {

    // Payment using gpay
    public void makePayment(String upiId,int pin){
        System.out.println("Payment successfully by using gpay!!");
    }

    // Payment using DebitCard
    public void makePayment(String cardHolderName,String cardNumber,int pin){
        System.out.println("Payment successfully by using debitcard");
    }

    // Payment using wallet
    public void makePayment(double walletBalance,int amount){
        System.out.println("Payment successfully by using wallet");
    }

}

public class CompileDemo {
    public static void main(String[] args) {
//        // println(); -> num,'A',"Susee",5.6
//        Calculator c = new Calculator();
//        c.add(10,20,40);

        Payment p = new Payment();
        p.makePayment("UPI2345T4F",2292);
        p.makePayment(2000,1500);
        p.makePayment("Suseendar","34567865",0206);
    }
}