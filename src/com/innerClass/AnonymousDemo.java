package com.innerClass;

interface Company{
    void rule();
}


public class AnonymousDemo {
    public static void main(String[] args) {

        Company c = new Company(){ // new AnonymousDemo$1();
            public void rule(){
                System.out.println("Follow the company rules");
            }
        };

        c.rule();

        Company c1 = new Company(){ // new AnonymousDemo$1();
            public void rule(){
                System.out.println("Follow the company rules");
            }
        };

        c1.rule();

        /*
        class AnonymousDemo$1 implements Company {
             public void rule(){
                System.out.println("Follow the company rules");
            }
        }
        */

    }
}
