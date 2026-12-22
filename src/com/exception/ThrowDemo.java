package com.exception;

public class ThrowDemo {

    public static void checkAge(int age) throws Exception{

        if(age >= 18){
            System.out.println("Eligible to vote");
        }else{
//            throw new RuntimeException("Not Eligible to vote");
            throw new Exception("Not Eligible to vote");
        }

    }

    public static void main(String[] args) {
        try {
            checkAge(15);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
