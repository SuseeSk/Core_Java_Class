package com.multiDemo;

class Daemon extends Thread {
    public void run(){
        for(int i=1;i<=20;i++) {
            System.out.println("Background task running.... -> " + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}

public class DaemonDemo {
    public static void main(String[] args) {
        Daemon d = new Daemon();
        d.setDaemon(true);
        d.start();
//        System.out.println("isDaemon : " + d.isDaemon());
        for(int i=1;i<=10;i++) {
            System.out.println("Main task running.... -> " + i);
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
    }
}