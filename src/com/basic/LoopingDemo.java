package com.basic;

import java.util.Scanner;

// Looping -> For , While , Do-While , For-Each [Array]
/*
For
---
Syntax

for(initialization;condition;inc/dec){
    // statement
}

Welcome -> 5

i=1; i<=5 -> 1<=5 -> T; Welcome : 1 ; i++ ; i=2
i=2; i<=5 -> 2<=5 -> T; Welcome : 2 ; i++ ; i=3
i=3; i<=5 -> 3<=5 -> T; Welcome : 3 ; i++ ; i=4
i=4; i<=5 -> 4<=5 -> T; Welcome : 4 ; i++ ; i=5
i=5; i<=5 -> 5<=5 -> T; Welcome : 5 ; i++ ; i=6
i=6; i<=5 -> 6<=5 -> F -> end;

While
------
syntax

initialization ;
while (condition){
   statement ;
   inc/dec ;
}

Instagram -> Login -> username , password -> user1   -> 3 attempt
                                          -> user2   -> 7 attempt

do-while
--------
initialization ;
do{
   // statement ;
   // inc / dec ;
}while(condition);

*/
public class LoopingDemo {
    public static void main(String[] args) {
        int i;
        for(i = 1;i<=5;i++){
            System.out.println("Welcome : " + i);
        }

        System.out.println("\nPrint 1 to 10 Numbers : ");
        for(int j=1;j<=10;j++){
            System.out.println(j);
        }

        System.out.println("\nPrint 10 to 1 numbers : ");
        for(int j=10;j>=1;j--){
            System.out.println(j);
        }

        System.out.println("\nPrint Even numbers : ");
        for(int j=1;j<=10;j++){
            if(j%2==0){
                System.out.println(j);
            }
        }
    }
}

class WhileDemo {
    public static void main(String[] args) {

//        int i = 1;
//        while ( i <= 10 ){
//            System.out.println(i);
//            i++;
//        }

        Scanner sc = new Scanner(System.in);
        boolean b = true;
//        while(b){
//            System.out.println("Enter your username : ");
//            String username = sc.next();
//
//            System.out.println("Enter your password : ");
//            int password = sc.nextInt();
//            if(username.equals("susee") && password == 12345){
//                System.out.println("Login Successfully");
//                b = false;
//            }else{
//                System.out.println("Please enter your valid credentials!!!");
//            }
//        }

        int i=10;
        do{
            System.out.println(i); // 10
            i++;
        }while(i<=1); // 10 <= 1 -> F
    }
}

/*
Nested For Loop

* * * * *
* * * * *
* * * * *
* * * * *
* * * * *

*
* *
* * *
* * * *
* * * * *

1
1 2
1 2 3
1 2 3 4
1 2 3 4 5

1
2 2
3 3 3
4 4 4 4
5 5 5 5 5
*/
/*
for(int i=1;i<=5;i++){ // row
            for(int j=1;j<=5;j++){ // column
                System.out.print("* ");
            }
            System.out.println();
        }

i=1; 1<=5 -> T
              j=1; j<=5 -> 1<=5 -> T -> * -> j++;
              j=2; j<=5 -> 2<=5 -> T -> * * -> j++;
              j=3; j<=5 -> 3<=5 -> T -> * * * -> j++;
              j=4; j<=5 -> 4<=5 -> T -> * * * * -> j++;
              j=5; j<=5 -> 5<=5 -> T -> * * * * * -> j++;
              j=6; j<=6 -> 6<=5 -> F -> i++

*/


class NestedFor {
    public static void main(String[] args) {
        System.out.println("Pattern 1 ");
        for(int i=1;i<=5;i++){ // row
            for(int j=1;j<=5;j++){ // column
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("\nPattern 2 ");
        for(int i=1;i<=5;i++){ // row
            for(int j=1;j<=i;j++){ // column
                System.out.print("* ");
            }
            System.out.println();
        }

        System.out.println("\nPattern 3 ");
        for(int i=1;i<=5;i++){ // row
            for(int j=1;j<=i;j++){ // column
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}