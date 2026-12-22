package com.methods;

class Parent {
    void parentProperty(){
        System.out.println("Parent Property!!!");
    }
}

class Child extends Parent{
    void childProperty(){
        System.out.println("Child Property!!");
    }
}

public class InheritanceDemo {
    public static void main(String[] args) {
        Child c = new Child();
        c.childProperty();
        c.parentProperty();
    }
}

class Course{
    String course;

    Course(String course1){
        course = course1;
    }
}

class UniqStudent extends Course{
    String name;
    int rollNo;

    UniqStudent(String name1,int rollNo1,String course1){
        super(course1);
        name = name1;
        rollNo = rollNo1;
    }

    void displayCourseDetails(){
        System.out.println("Name : " + name);
        System.out.println("RollNo : " + rollNo);
        System.out.println("Course : " + course);
    }

    public static void main(String[] args) {
        UniqStudent ob = new UniqStudent("Suseendar",1001,"Java");
        ob.displayCourseDetails();

        UniqStudent ob1 = new UniqStudent("Jeeva",1002,"Python");
        ob1.displayCourseDetails();
    }
}

//class GrandFather {
//    void grandFatherProperty(){
//        System.out.println("GrandFather Property !!!");
//    }
//}
//
//class Father extends GrandFather {
//    void fatherProperty(){
//        System.out.println("Father Property!!!");
//    }
//}
//
//class Son extends Father {
//    void sonProperty(){
//        System.out.println("Son Property");
//    }
//
//    public static void main(String[] args) {
//        Son s = new Son();
//        s.sonProperty();
//        s.fatherProperty();
//        s.grandFatherProperty();
//    }
//}

// Hierarchical
class Father {
    void fatherProperty(){
        System.out.println("Father Property");
    }
}

class Child1 extends Father {
    void child1Property(){
        System.out.println("Child1 Property!!!");
    }
}

class Child2 extends Father {
    void child2Property(){
        System.out.println("Child2 Property!!");
    }

    public static void main(String[] args) {
        System.out.println("Child1 Object : ");
        Child1 c = new Child1();
        c.child1Property();
        c.fatherProperty();

        System.out.println("Child2 Object : ");
        Child2 c2 = new Child2();
        c2.child2Property();
        c2.fatherProperty();
    }
}