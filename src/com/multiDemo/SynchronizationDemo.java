package com.multiDemo;

class Bank {
    static int balance = 1000;

    void withdraw(int amount){
        System.out.println("Welcome to Indian Bank ATM");
        synchronized (this) {
            if (amount <= balance) {
                balance -= amount;
                System.out.println(amount + " withdraw successfully!!!");
                System.out.println("Remaining Balance : " + balance);
            } else {
                System.out.println("Insufficient Balance from atm");
            }
        }
    }

    void transferAmount(int amount){
        System.out.println("Welcome to Gpay");
        synchronized (this) {
            if (amount <= balance) {
                balance -= amount;
                System.out.println(amount + " transfer successfully!!!");
                System.out.println("Remaining Balance : " + balance);
            } else {
                System.out.println("Insufficient Balance from gpay");
            }
        }
    }
}

class ATMThread extends Thread {

    Bank b;
    int amount;
    ATMThread(Bank b,int amount){
        this.b = b;
        this.amount = amount;
    }

    public void run(){
        b.withdraw(amount);
    }
}

class GpayThread extends Thread {
    Bank b;
    int amount;

    GpayThread(Bank b,int amount){
        this.b = b;
        this.amount = amount;
    }

    public void run(){
        b.transferAmount(amount);
    }
}

public class SynchronizationDemo {
    public static void main(String[] args) {

//        Bank b = new Bank();
        Bank b1 = new Bank();
        Bank b2 = new Bank();

        ATMThread atm = new ATMThread(b1,600);
        GpayThread gpay = new GpayThread(b1,700);

        atm.start();
        gpay.start();

    }
}
