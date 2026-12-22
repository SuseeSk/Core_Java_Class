package com;

interface Payment1{

    int data = 100; // public static final int data;

    void pay(); // public abstract void pay();

    void show();

}

interface Transaction {

    void transactionHistory();

    void show();

}

class Gpay1 implements Payment1,Transaction{

    public void pay(){
        System.out.println("Payment using Gpay!!");
    }

    public void transactionHistory(){
        System.out.println("Transaction History Showen by Gpay");
    }

    public void show(){
        System.out.println("Show method!!!");
    }

}

//class PhonePe1 implements Payment1,Transaction{
//
//    public void pay(){
//        System.out.println("Payment using PhonePe!!");
//    }
//
//    public void transactionHistory(){
//        System.out.println("Transaction History Showen by Gpay");
//    }
//
//}

public class InterfaceDemo {
    public static void main(String[] args) {

//        PaymentGateWay p1;
//
//        p1 = new Gpay1();
//        p1.pay();

        Gpay1 g = new Gpay1();
        g.pay();
        g.transactionHistory();
        g.show();

//        Payment1 p2;
//
//        p2 = new PhonePe1();
//        p2.pay();

    }
}
