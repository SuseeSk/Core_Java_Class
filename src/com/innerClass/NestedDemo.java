package com.innerClass;

/*
Nested Class
=============
   1. Static Nested Class
   2. Non-Static Nested class [Inner class]
       -> Member Inner class
       -> Method local Inner class
       -> Anonymous Inner class

Syntax

class Outer {
    class Inner {
    }
}
*/

class Bank {
    private static int balance = 50000;

    void deposit(int amount){
        if(amount > 0){
            balance += amount;
            System.out.println(amount + " deposited successfully");
            System.out.println("Available Balance : " + balance);
        }else{
            System.out.println("Invalid Amount");
        }
    }

    // Member Inner class
    static class Gpay {
//        Bank b = new Bank();
        void transaction(int amount){
            if(amount <= balance){
                balance -= amount;
                System.out.println(amount + " transfer successfully");
                System.out.println("Remaining Balance : " + balance);
            }else{
                System.out.println("Insufficient Balance");
            }
        }

        void netBanking(){

            class CashBack {
                void reward(){
                    System.out.println("You won a 10 rupees cashback!!");
                }
            }

            CashBack c = new CashBack();
            c.reward();
        }
    }

}

public class NestedDemo {
    public static void main(String[] args) {

        Bank b = new Bank();
        b.deposit(10000);

//        Bank.Gpay g = b.new Gpay();
        Bank.Gpay g = new Bank.Gpay();
        g.transaction(20000);
        g.netBanking();
    }
}