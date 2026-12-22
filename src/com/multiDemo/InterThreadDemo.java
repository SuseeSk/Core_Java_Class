package com.multiDemo;

// Shopping [Tshirt , Flipkart]

class Ramraj {
    int tshirtCount = 20;

    synchronized void orderOfTshirt(int count){
        if(count <= tshirtCount){
            System.out.println(count + " tshirt ordered successfully");
            tshirtCount -= count;
            System.out.println("Available Tshirt count : " + tshirtCount);
        }else{
            System.out.println("Waiting....");
            try {
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            orderOfTshirt(count);
        }
    }

    synchronized void loadTshirt(int count){
        tshirtCount += count;
        System.out.println(count + " tshirt loaded successfully");
        System.out.println("Available Tshirt Count : " + tshirtCount);
        notify();
    }
}

class Flipkart extends Thread {

    Ramraj r;
    int count;

    Flipkart(Ramraj r,int count){
        this.r = r;
        this.count = count;
    }

    public void run(){
        r.orderOfTshirt(count);
    }

}

class LoadThread extends Thread {

    Ramraj r;
    int count;

    LoadThread(Ramraj r,int count){
        this.r = r;
        this.count = count;
    }

    public void run(){
        r.loadTshirt(count);
    }

}

public class InterThreadDemo {
    public static void main(String[] args) {
        Ramraj r = new Ramraj();

        Flipkart order = new Flipkart(r,50);
        LoadThread load = new LoadThread(r,100);

        order.start();
        load.start();
    }
}