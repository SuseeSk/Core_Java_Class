package com.exception;

import java.util.Scanner;

public class ExceptionDemo {
    int data = 100;
    public static void main(String[] args) {
        System.out.println("Hello!!!");

        // runtime exception
        // try , catch

        try {
            int a = 10 / 0;
            System.out.println(a);
        }catch (ArithmeticException e){
//            e.printStackTrace();
//            System.out.println(e.getMessage());
            System.out.println(e);
        }

//        int[] arr = {1,2,3,4,5};
//        System.out.println(arr[10]);

//        String s1 = "Hello";
//        System.out.println(s1.charAt(10));

//        Scanner sc = new Scanner(System.in);
//        int b = sc.nextInt();
//        System.out.println(b);

//        String str = null;
//        System.out.println(str.toUpperCase());

//        ExceptionDemo ob = null;
//        System.out.println(ob.data);

        System.out.println("End of program");
    }
}

class MutipleCatch {
    public static void main(String[] args) {
        System.out.println("Welcome");

        try{
            int a = 10/0;
            System.out.println(a);
            int arr[] = {1,2,3};
            System.out.println(arr[5]);
        }catch (ArithmeticException e){
            System.out.println("Cannot divisible by zero");
        }catch (ArrayIndexOutOfBoundsException e){
            System.out.println("Your Array length is 3");
        }catch (Exception e){
            System.out.println("Error occured");
        }

        System.out.println("End of program");
    }
}

class NestedTry {
    public static void main(String[] args) {
        System.out.println("Welcome");

        try{
            try{
                int arr[] = {1,2,3};
                System.out.println(arr[10]);
            }catch (ArrayIndexOutOfBoundsException e){
                System.out.println(e);
            }
            int a = 10/0;
            System.out.println(a);
        }catch (ArithmeticException e){
            System.out.println(e);
        }

        System.out.println("End of program");
    }
}

// Finally block -> Resources

class FinallyDemo {
    public static void main(String[] args) {
        System.out.println("Welcome");

        try{
            int a = 10/2;
            System.out.println(a);
        }catch (ArithmeticException e){
            System.out.println(e);
        }finally {
            System.out.println("Resources closed");
        }

        System.out.println("End of program");
    }
}
