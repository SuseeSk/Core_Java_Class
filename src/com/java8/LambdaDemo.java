package com.java8;

interface Calculator{
    void add(int a,int b);
}

// sub class
// anonymous inner clas
// lambda expression -> anonymous inner class

public class LambdaDemo {
    public static void main(String[] args) {

        Calculator c = new Calculator() {
            @Override
            public void add(int a,int b) {
                System.out.println("Anonymous Result : " + (a+b));
            }
        };

        Calculator c1 = (a,b) -> {
            System.out.println("Lambda Result : " + (a+b));
        };

        c.add(10,20);
        c1.add(40,30);


    }
}
