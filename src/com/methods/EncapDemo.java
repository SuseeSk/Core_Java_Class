package com.methods;

/*
Access Modifier
---------------
1. public
2. private
3. protected
4. default

*/

public class EncapDemo {
    public int publicData = 100;
    private String privateData = "Private Data";
    int defaultData = 200;
    protected String protectedData = "Protected Data";

    public static void main(String[] args) {
        EncapDemo ob = new EncapDemo();
        System.out.println("Inside the class : " + ob.publicData);
        System.out.println("Inside the class [Private Data] : " + ob.privateData);
        System.out.println("Inside the class [Default Data] : " + ob.defaultData);
        System.out.println("Inside the class [Protected Data] : " + ob.protectedData);
    }
}

class Bank {
    private int balance = 50000;

    // setter method
    public void deposit(int amount){
        if(amount > 0) {
            balance += amount;
            System.out.println(amount + " deposited successfully!!");
        }else {
            System.out.println("Invalid Amount");
        }
    }

    public int getBalance(){
        return balance;
    }
}

class User {
    public static void main(String[] args) {
        Bank b = new Bank();
        b.deposit(10000);
        System.out.println("Balance : " + b.getBalance());
    }
}