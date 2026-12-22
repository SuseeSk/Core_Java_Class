package com.ArrayDemo;

import java.util.Arrays;

class Student {

    String name;
    int id;

    Student(String name,int id){
        this.name = name;
        this.id = id;
    }

    void display(){
        System.out.println("Name : " + name + " -> " + "Id : " + id);
    }
}

public class ArrayOfObjects {
    public static void main(String[] args) {

        Student s1 = new Student("Suseendar",101);
        Student s2 =  new Student("Akil",102);
        Student s3 = new Student("Jeeva",103);

        Student [] object = {s1,s2,s3};

        for(Student s : object){
            s.display();
        }

    }
}

class AnonymousArray {

    static void display(int [] a){
        for(int val : a){
            System.out.println(val);
        }
    }

    static int[] array(){
        int a[] = {10,20,30,40,50};

        return a;
    }

    public static void main(String[] args) {
//        System.out.println(Arrays.toString(new int[]{1,2,4}));
//        display(new int[]{1,2,3,4,5});

        System.out.println(Arrays.toString(array()));
    }
}

class ArraysDemo{
    public static void main(String[] args) {

        int [] a = {20,1,5,0,10};

        System.out.println("Before Sorting : " + Arrays.toString(a));
        Arrays.sort(a);
        System.out.println("After Sorting : " + Arrays.toString(a));

        System.out.println("Binary Search : " + Arrays.binarySearch(a,5));

        int z1[] = {1,2,3,4,5};
        int z2[] = {1,2,4,3,5};

        System.out.println("Equals : " + Arrays.equals(z1,z2));
    }
}