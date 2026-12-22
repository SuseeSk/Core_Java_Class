package com.multiDemo;

class Runnable1 implements Runnable{

    public void run(){
        for(int i=1;i<=5;i++){
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("Runnable Thread : " + i);
        }
    }

}

public class RunnableDemo {
    public static void main(String[] args) {

        Runnable1 ob = new Runnable1();

        Thread t1 = new Thread(ob);
        t1.start();

    }
}