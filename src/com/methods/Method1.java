package com.methods;

import java.util.Scanner;

class JumpingDemo{
    public static void main(String[] args) {
        // break , continue

        for(int i=1;i<=10;i++){
            if(i==5)
               // break; // exit the entire loop
                continue; // skip the iteration
            System.out.println(i);
        }
    }
}

class PredefinedMethod {
    public static void main(String[] args) {

        // Math -> max , min , round

        System.out.println("Maximum : " + Math.max(23,45));
        System.out.println("Minimum : " + Math.min(23,45));
    }
}
/*
1. Non-return type without arguments [void]
2. Non-return type with arguments [void]
3. return type without arguments [primitive,non-primitive]
4. return type with arguments [primitive,non-primitive]
*/

public class Method1 {
    // 1. Non-return type without arguments [void]
    public void add(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st number : ");
        int num1 = sc.nextInt();
        System.out.println("Enter 2nd number : ");
        int num2 = sc.nextInt();

        int res = num1 + num2;
        System.out.println("Result : " + res);
    }

    // 2. Non-return type with arguments
    public static void sub(int a,int b){
        int res = a-b;
        System.out.println("Result  : " + res);
    }
    public static void main(String[] args) {
//        Method1 ob = new Method1();
//        ob.add();
//        ob.add();
        sub(20,10);
    }
}

class Return1{

    // 3. Return type without arguments
    public static int mul(){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter 1st number : ");
        int num1 = sc.nextInt();
        System.out.println("Enter 2nd number : ");
        int num2 = sc.nextInt();
        int res = num1*num2; // 23*23
        return res;
    }

    // 4. Return type with arguments
    public static int div(int a,int b){
        int c = a/b;
        return c;
    }

    public static void main(String[] args) {
//        System.out.println("Result : " + mul()); // print , store a value into variable
//
//        int total = mul();
//        System.out.println("Total : " + total);

        System.out.println("Result : " + div(10,2));

    }
}

class Student{
    String name;
    int id;

    public static Student getObject(){
        return new Student();
    }

    public static void main(String[] args) {
        Student s1 = getObject();
        s1.name = "Suseendar";
        s1.id = 101;

        Student s2 = getObject();
        s2.name = "Akil";
        s2.id = 102;

        Student s3 = getObject();
        s3.name = "Jeeva";
        s3.id = 103;

        System.out.println(s1.name + " " + s1.id);
        System.out.println(s2.name + " " + s2.id);
        System.out.println(s3.name + " " + s3.id);
    }
}