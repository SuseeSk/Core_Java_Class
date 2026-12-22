package com.collectionDemo;

import java.util.ArrayList;

import java.util.Iterator;
import java.util.ListIterator;

public class Cursor {
    public static void main(String[] args) {
        ArrayList<Integer> k = new ArrayList<>();
        k.add(12);
        k.add(56);
        k.add(67);
        k.add(1);

        Iterator<Integer> i =  k.iterator(); // new Itr();
        while (i.hasNext()){

            Integer i1 = i.next();
            if(i1.equals(56))
                i.remove();

        }
        // 12 56 67 1

        System.out.println(k);
    }
}

class ListIteratorDemo {
    public static void main(String[] args) {
        ArrayList<Integer> k = new ArrayList<>();
        k.add(12);
        k.add(56);
        k.add(67);
        k.add(1);

        ListIterator<Integer> l = k.listIterator(); // new ListItr();

        while(l.hasNext()){
            Integer i = l.next();
            if(i.equals(56))
                l.add(100);

            if(i.equals(67))
                l.set(76);
        }

        System.out.println("ListIterator : " + k);

//        while(l.hasPrevious()){
//            System.out.println(l.previous());
//        }
    }
}
