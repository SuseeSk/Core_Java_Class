package com;

class Instagram{
    void chatIcon(){
        System.out.println("Right Side Top");
    }
}

class NewInstagram extends Instagram{
    void chatIcon(){
        System.out.println("Bottom");
    }
}

public class RunTimeDemo {
    public static void main(String[] args) {
        NewInstagram ob = new NewInstagram();
        ob.chatIcon();
    }
}

class PaymentGateway {
    void payment(){
        System.out.println("Payment Successfully");
    }
}

class Gpay extends PaymentGateway{
    void payment(){
        System.out.println("Payment Successfully by using Gpay");
    }
}

class PhonePe extends PaymentGateway{
    void payment(){
        System.out.println("Payment successfully by using PhonePe");
    }

    public static void main(String[] args) {
        PaymentGateway ob; // Upcasting -> Parent Object reference -> Child Class Object creation
        ob = new PhonePe();
        ob.payment();
    }
}