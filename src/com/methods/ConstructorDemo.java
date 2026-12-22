package com.methods;

/*
className ref = new defaultConstructor; className();
*/

public class ConstructorDemo {

    String name;

    ConstructorDemo(){
        System.out.println("No args constructor");
    }

    ConstructorDemo(String name1){
        name = name1;
    }

    public void setValue(String name1){
        name = name1;
    }

    public static void main(String[] args) {
//        ConstructorDemo ob = new ConstructorDemo("Jeeva");
//        ob.name = "Suseendar";

        ConstructorDemo ob = new ConstructorDemo();
//        ob.setValue("Jeeva");
        System.out.println(ob.name);
    }
}
