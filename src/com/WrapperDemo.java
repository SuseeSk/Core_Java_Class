package com;

import java.util.ArrayList;

public class WrapperDemo {
    public static void main(String[] args) {

        // Boxing & AutoBoxing -> primitive to object
        // UnBoxing & AutoUnBoxing -> object to primitive

        WrapperDemo ob = new WrapperDemo();
        System.out.println(ob.getClass());

        int a = 10; // primitive
        Integer i = Integer.valueOf(a); // Boxing [Manual]
        System.out.println(i.getClass());

        Integer i1 = a; // AutoBoxing [Compiler] => Integer.valueOf(a);
        System.out.println(i1);

        Integer val = Integer.valueOf(100); // Object to primitve UnBoxing

        int val1 = val.intValue();
        System.out.println(val1);

        int val2 = val;
        System.out.println(val2);
    }
}

class ObjectDemo implements Cloneable{

    String name;
    int id;

    public String toString()
    {
        return name + " -> " + id;
    }
    public static void main(String[] args) throws CloneNotSupportedException {

        ObjectDemo ob = new ObjectDemo();
        ob.name = "Suseendar";
        ob.id = 101;

        ObjectDemo ob1 = (ObjectDemo) ob.clone();

//        System.out.println(ob1.name + " " + ob1.id);

        System.out.println(ob.toString() + " " + ob1.toString());

    }
}

class GarbageDemo {

    public void finalize(){
        System.out.println("Garbage Collector called!!!");
    }

    public static void main(String[] args) {

        // 1. Nulling the reference
        GarbageDemo ob = new GarbageDemo(); // 1000
//        ob = null;

        // 2. Reassign the object reference
//        ob = new GarbageDemo();

        // 3. Anonymous object
//        new GarbageDemo();

        // 4. inside the method we create an object
        ob.show();
        System.gc();
    }

    public void show(){
        GarbageDemo ob1 = new GarbageDemo();
    }

}