package com;

abstract class Bank {

    abstract public void loan();

    void atm(){
        System.out.println("ATM Provided!!!");
    }

    Bank(int a){
        System.out.println("Bank Constructor!!!");
    }
}

class HomeLoan extends Bank {
    /*
    HomeLoan(){
       super();
    }
    */
    HomeLoan(int a){
        super(a);
    }
    public void loan(){
        System.out.println("Home Loan Activated!!!");
    }
}

//class EducationLoan extends Bank {
//    public void loan(){
//        System.out.println("Education Loan Activated!!");
//    }
//}

public class AbstractDemo {
    public static void main(String[] args) {

        Bank customer1;

        customer1 = new HomeLoan(1);

//        customer1.loan();
//        customer1.atm();
//
//        Bank customer2;
//
//        customer2 = new EducationLoan();
//        customer2.loan();
//        customer2.atm();

//        Bank b = new Bank();
    }
}
