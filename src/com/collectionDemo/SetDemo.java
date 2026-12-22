package com.collectionDemo;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.TreeSet;

public class SetDemo {
    public static void main(String[] args) {

        Set<Integer> k = new HashSet<>();
        k.add(10);
        k.add(12);
        k.add(1);
        k.add(5);

        System.out.println("Set : " + k);

        int defaultCapacity = 16;

        // 10
//        int hash = Integer.valueOf(10).hashCode();
//        System.out.println("Hash of 10 : " +hash);
//
//        int index = hash % defaultCapacity;
//        System.out.println("Index of 10 : " +index);

        // 12
        int hash = Integer.valueOf(12).hashCode();
        System.out.println("Hash of 12 : " +hash);

        int index = hash % defaultCapacity;
        System.out.println("Index of 12 : " +index);

    }
}

class LinkedHashSetDemo {
    public static void main(String[] args) {
        LinkedHashSet<Integer> k = new LinkedHashSet<>();
        k.add(10);
        k.add(12);
        k.add(1);
        k.add(5);

        // LinkedList
        /*
        HashSet
        --------
        Bucket
           1. key
           2. value
           3. hash
           4. linkedlist / red-black

        LinkedHashSet  -> LinkedHashSet + linkedList
        -------------

        Bucket
           1. prev
           2. key
           3. value
           4. hash
           5. next

          10 [3] -> null | 10 | null
          20 [6] -> null | 10 | 6 <-> 3 | 20 | null
        */
    }
}

class TreeSetDemo {
    public static void main(String[] args) {
        TreeSet<Integer> t = new TreeSet<>();
        t.add(100);
        t.add(50);
        t.add(10);
        t.add(20);
        t.add(4);

        System.out.println("TreeSet : " + t);
        System.out.println("Ceiling : " + t.ceiling(25));
        System.out.println("Floor : " + t.floor(19));
        System.out.println("DescendingSet : " + t.descendingSet());
        System.out.println("Higher : " + t.higher(20));
        System.out.println("Lower : " + t.lower(20));
        System.out.println("SortedSet HeadSet : " + t.headSet(50));
        System.out.println("Navigable HeadSet : " + t.headSet(50,false));
        System.out.println("SortedSet TailSet : " + t.tailSet(20));
        System.out.println("Navigable TailSet : " + t.tailSet(20,false));
    }
}