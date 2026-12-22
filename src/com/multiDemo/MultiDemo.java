package com.multiDemo;

class Thread1 extends Thread{

    public void run(){
        for(int i=1;i<=5;i++){
//            try {
//                Thread.sleep(1000);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
            System.out.println(Thread.currentThread().getName() + " -> " + i);
        }
    }

}

public class MultiDemo {
    public static void main(String[] args) throws InterruptedException {
        Thread1 ob = new Thread1();
        Thread1 ob1 = new Thread1();

//        ob.setPriority(8);
//        ob1.setPriority(3);

        ob.start();
        ob1.start();

        ob.join();
        ob1.join();

        for(int i=1;i<=5;i++){
//            try {
//                Thread.sleep(2000);
//            } catch (InterruptedException e) {
//                throw new RuntimeException(e);
//            }
            System.out.println("Main Thread : " + i);
        }
//
//        System.out.println(ob.getPriority());
//        System.out.println(Thread.currentThread().getPriority());
//        System.out.println(Thread.currentThread().getName());
    }
}