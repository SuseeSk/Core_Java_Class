package com.exception;

class InsufficientBalanceException extends RuntimeException{
    InsufficientBalanceException(String s){
        super(s);
    }
}

class LimitReachedException extends RuntimeException{
    LimitReachedException(String s){
        super(s);
    }
}

class AtmApplication {

    static int balance = 20000;
    static int limit = 10000;

    static void withdraw(int amount){
        if(amount <= balance){
            if(amount <= limit){
                balance -= amount;
                System.out.println(amount + " withdraw successfully");
                System.out.println("Remaining balance : " + balance);
            }else {
                throw new LimitReachedException("Your Limit is 10000/- only");
            }
        }else{
            throw new InsufficientBalanceException("Your Balance is too low!!");
        }

    }

}


public class UserDefinedDemo {
    public static void main(String[] args) {
        AtmApplication.withdraw(30000);
    }
}
