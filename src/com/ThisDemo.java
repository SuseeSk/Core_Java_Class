package com;

// This -> variable , method , constructor [Current class object]
// Super -> variable , method , constructor [Parent class object]

public class ThisDemo {

    String name;
    int id;

    ThisDemo(String name,int id){
        this(1);
        System.out.println("Two args constructor");
        this.name = name; // name -> suseendar [name = name]
        this.id = id;

    }

    ThisDemo(){
        System.out.println("No args constructor");
    }

    ThisDemo(int a){
        this();
        System.out.println("One args constructor");
    }

//    public void method1(){
//        System.out.println("Method1 Executing...");
//    }
//
//    public void method2(){
//        method1(); // this.method1();
//        System.out.println("Method2 Executing...");
//    }

    public static void main(String[] args) {
        ThisDemo ob = new ThisDemo("Suseendar",101);
        System.out.println(ob.name + " " + ob.id);
//        ob.method2();
    }
}

class Parent {
    int data = 100;

    void method(){
        System.out.println("Method1 Executing....");
    }
    Parent(int a){
        System.out.println("Parent constructor");
    }
}
class Child extends Parent{

    int data = 200;

    void method(){
        System.out.println("Child Method...");
        System.out.println(super.data);
        super.method();
    }

    /*
    Child(){
        super();
    }
    */

    Child(){
        super(1);
    }

    public static void main(String[] args) {
        Child c = new Child();
//        c.method();
    }

}

// Final Keyword  -> variable , method , class
class FinalDemo {
    final static int data = 100;
    public static void main(String[] args) {

    }
}