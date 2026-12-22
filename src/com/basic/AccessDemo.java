package com.basic;

import com.methods.EncapDemo;

public class AccessDemo extends EncapDemo{
    public static void main(String[] args) {
        EncapDemo ob = new EncapDemo();
        System.out.println("Outside the package : " + ob.publicData);
        AccessDemo ob1 = new AccessDemo();
        System.out.println("Outside the Package [Protected Data] : " + ob1.protectedData);
    }
}
