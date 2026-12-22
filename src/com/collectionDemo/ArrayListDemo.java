package com.collectionDemo;

import java.io.*;
import java.util.ArrayList;

public class ArrayListDemo {
    public static void main(String[] args) {

        // Non-generic
        ArrayList al = new ArrayList();
        al.add("Suseendar");
        al.add('C');
        al.add(12);
        al.add(4.5);
        al.add(true);


        // Generic
        ArrayList<Integer> k = new ArrayList<>();
        k.add(34);
        k.add(23);
        k.add(12);
        k.add(89);
        k.add(0,1000);

        System.out.println(al);
        System.out.println(k);

        ArrayList<Integer> k1 = new ArrayList<>();
        k1.add(1000);
        k1.add(2000);
        k1.add(3000);
//        k1.addAll(k);
        k1.addAll(1,k);
//        k1.clear();
        System.out.println("ArrayList k1 : " + k1);
        System.out.println("Get : " + k1.get(0));
        System.out.println("Remove using index : " + k1.remove(1));
        System.out.println("Remove using object : " + k1.remove((Integer)12));
//        System.out.println("Remove All using Remove the other collection : " + k1.removeAll(k));
        System.out.println("Set : " + k1.set(0,4000));
        System.out.println("SubList : " + k1.subList(0,3));
        System.out.println("Size : " + k1.size());
        System.out.println("ArrayList k1 : " + k1);


    }
}

class IterateArrayList {
    public static void main(String[] args) {

        // Non-generic
        ArrayList al = new ArrayList();
        al.add("Suseendar");
        al.add('C');
        al.add(12);
        al.add(4.5);
        al.add(true);


        // Generic
        ArrayList<Integer> k = new ArrayList<>();
        k.add(34);
        k.add(23);
        k.add(12);
        k.add(89);
        k.add(0,1000);

        System.out.println("For Loop using generic collection");
        for(int i=0;i<k.size();i++){
            System.out.println(k.get(i));
        }

        System.out.println("\nForEach Loop using generic collection");
        for(int val : k){
            System.out.println(val);
        }

        System.out.println("\nFor loop using non-generic collection");
        for(int i=0;i<al.size();i++){
            System.out.println(al.get(i));
        }

        System.out.println("\nFor Each Loop using non-generic Collection");
        for(Object o : al){
            System.out.println(o);
        }

    }
}

// UserDefined Object
class Student implements Serializable {

    String name;
    int id;

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
    }

    @Override
    public String toString() {
        return "Student{" +
                "name='" + name + '\'' +
                ", id=" + id +
                '}';
    }

    public static void main(String[] args) {

        Student s1 = new Student("Suseendar",101);
        Student s2 = new Student("Jeeva",102);
        Student s3 = new Student("Mani",103);

        ArrayList<Student> k = new ArrayList<>();
        k.add(s1);
        k.add(s2);
        k.add(s3);

        System.out.println(k);

    }

}

// Serialization & Deserialization

class Test {
    public static void main(String[] args) throws IOException, ClassNotFoundException {
        Student s1 = new Student("Suseendar",101);
        Student s2 = new Student("Jeeva",102);
        Student s3 = new Student("Mani",103);

        ArrayList<Student> k = new ArrayList<>();
        k.add(s1);
        k.add(s2);
        k.add(s3);

        FileOutputStream fous = new FileOutputStream("C:\\File_Handling_44\\Java1\\ArrayList1.txt");

        ObjectOutputStream ous = new ObjectOutputStream(fous);
        ous.writeObject(k);
        ous.close();
        fous.close();

        System.out.println("Written Successfully!!!");

        FileInputStream fis = new FileInputStream("C:\\File_Handling_44\\Java1\\ArrayList1.txt");

        ObjectInputStream ois = new ObjectInputStream(fis);

        ArrayList k1 = (ArrayList) ois.readObject();

        System.out.println(k1);
    }
}