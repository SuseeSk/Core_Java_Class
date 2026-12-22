package com.collectionDemo;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class UniqEmployee {
    String name;
    Integer empId;

    public UniqEmployee(String name, Integer empId) {
        this.name = name;
        this.empId = empId;
    }

    @Override
    public String toString() {
        return "UniqEmployee{" +
                "name='" + name + '\'' +
                ", empId=" + empId +
                '}';
    }
}

class IdComparator implements Comparator<UniqEmployee>{

    public int compare(UniqEmployee u1,UniqEmployee u2){
        return u1.empId.compareTo(u2.empId);
    }

}

class NameComparator implements Comparator<UniqEmployee>{

    public int compare(UniqEmployee u1,UniqEmployee u2){
        return u1.name.compareTo(u2.name);
    }

}

public class ComparatorDemo {
    public static void main(String[] args) {

        UniqEmployee e1 = new UniqEmployee("Jeeva",104);
        UniqEmployee e2 = new UniqEmployee("Akil",101);
        UniqEmployee e3 = new UniqEmployee("Kalai",102);

        ArrayList<UniqEmployee> k = new ArrayList<>();
        k.add(e1);
        k.add(e2);
        k.add(e3);

        Collections.sort(k,new IdComparator());

        System.out.println("ArrayList using IdComparator : " + k);

        Collections.sort(k,new NameComparator());

        System.out.println("ArrayList using NameComparator : " + k);
    }
}
