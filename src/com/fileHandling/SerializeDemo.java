package com.fileHandling;

import java.io.*;

class Student implements Serializable {
    String name;
    int id;

    Student(String name,int id){
        this.name = name;
        this.id = id;
    }
}

public class SerializeDemo {
    public static void main(String[] args) throws IOException, ClassNotFoundException {

        Student s1 = new Student("Suseendar",101);
        Student s2 = new Student("Jeeva",102);

        FileOutputStream fous = new FileOutputStream("C:\\File_Handling_44\\Java1\\Student.txt");
        ObjectOutputStream ous = new ObjectOutputStream(fous);

        ous.writeObject(s1);
        ous.writeObject(s2);

        ous.close();
        fous.close();

        System.out.println("Object Written!!!");


        FileInputStream fis = new FileInputStream("C:\\File_Handling_44\\Java1\\Student.txt");
        ObjectInputStream ois = new ObjectInputStream(fis);

        Student ob1 = (Student) ois.readObject();
        Student ob2 = (Student) ois.readObject();

        System.out.println(ob1.name + " " + ob1.id);
        System.out.println(ob2.name + " " + ob2.id);

    }
}
