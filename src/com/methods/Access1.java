package com.methods;

public class Access1 {
    public static void main(String[] args) {
        EncapDemo ob = new EncapDemo();
        System.out.println("Outside the class : " + ob.publicData);
        System.out.println("Outside the class [Default Data] : " + ob.defaultData);
        System.out.println("Inside the class [Protected Data] : " + ob.protectedData);
    }
}
