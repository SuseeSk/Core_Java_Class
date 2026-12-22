package com.stringDemo;

public class StringBufferDemo {
    public static void main(String[] args) {

        StringBuffer sb = new StringBuffer("Hello");
        System.out.println("StringBuffer : " + sb);

        sb.append(" World");
        System.out.println("Append : " + sb);

        sb.deleteCharAt(0);
        System.out.println("DeleteCharAt : " + sb);

        sb.delete(0,4);
        System.out.println("Delete : " + sb);

        sb.insert(0,"Hello");
        System.out.println("Insert : " + sb);

        sb.replace(0,5,"Java");
        System.out.println("Replace : " + sb);

        sb.reverse();
        System.out.println("Reverse : " + sb);

//        String s1 = new String("Java");
//        s1 = s1.concat(" Program");
//        System.out.println(s1);
    }
}

// Hello => reverse , duplicate , remove duplicate , a2b3c4 -> aabbbcccc

class Reverse {
    public static void main(String[] args) {
        String s1 = new String("Hello");

//        String reverse = "";
        StringBuffer reverse = new StringBuffer("");

        for(int i=s1.length()-1;i>=0;i--){
            reverse.append(i);
        }

        System.out.println("Original : " + s1);
        System.out.println("Reverse : " + reverse);
    }
}