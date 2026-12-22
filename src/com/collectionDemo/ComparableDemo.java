package com.collectionDemo;

import java.util.ArrayList;
import java.util.Collections;

class Employee implements Comparable<Employee>{

    String name;
    Integer empId;

    public Employee(String name, Integer empId) {
        this.name = name;
        this.empId = empId;
    }

    public int compareTo(Employee e){


//        if(this.empId < e.empId){
//            return 1;
//        }else if(this.empId > e.empId){
//            return -1;
//        }else{
//            return 0;
//        }

        return this.name.compareTo(e.name);
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", empId=" + empId +
                '}';
    }
}

public class ComparableDemo {
    public static void main(String[] args) {

        Employee e1 = new Employee("Jeeva",104);
        Employee e2 = new Employee("Akil",101);
        Employee e3 = new Employee("Kalai",102);

        ArrayList<Employee> k = new ArrayList<>();
        k.add(e1);
        k.add(e2);
        k.add(e3);

        Collections.sort(k); // -> compareTo
        // Collections.sort(k,comparator object);

        System.out.println(k);

    }
}
