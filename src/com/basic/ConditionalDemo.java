package com.basic;

import java.util.Scanner;

// Assignment -> = , += , -= , *= , /=
// a = a+10 -> a+=10

// Control Statement -> Conditional , Looping , Jumping
// Control Statement -> Used to control the flow of program.
// Conditional -> Simple If , If-Else , Else If Ladder , Nested If , Switch
// Looping -> for , while , do-while , for-each
// Jumping -> break , continue
/*
Simple If

syntax
if(condition){

  // statement
}
*/
public class ConditionalDemo {
    public static void main(String[] args) {
        System.out.println("Welcome!!!");
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the mark : ");
        int mark = sc.nextInt();
//        if(mark >= 35){ // 15 >= 35 -> F
//            System.out.println("Pass");
//        }

        if(mark >= 35){
            System.out.println("Pass");
        }
        else{
            System.out.println("Fail");
        }

        System.out.println("End of Program");
    }
}

/*
Scanner
-------
Scanner is a predefined class.
It is used to get a input from user.
It is also used to read a file.

nextByte();
nextShort();
nextInt();
nextLong();
nextFloat();
nextDouble();
nextBoolean();

next();
nextLine();

next().charAt(index);

import java.util.Scanner;

Scanner sc = new Scanner(System.in);

*/

class UserInput {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

//        System.out.println("Enter the byte value : ");
//        byte a = sc.nextByte();
//        System.out.println("Byte Value : " + a);
//
//        System.out.println("Enter the short value : ");
//        short s = sc.nextShort();
//        System.out.println("Short Value : " + s);
//
//        System.out.println("Enter the int value : ");
//        int b = sc.nextInt();
//        System.out.println("Int Value : " + b);
//
//        System.out.println("Enter the long value : ");
//        long l = sc.nextLong();
//        System.out.println("Long value : " + l);

//        System.out.println("Enter the string : ");
//        String s1 = sc.nextLine();
//        System.out.println("String Value : " + s1);

        // Siva
        // 0123

        System.out.println("Enter the String : ");
        char ch = sc.next().charAt(1);
        System.out.println("Character : " + ch);
    }
}

// ElseIfLadder
class ElseIfLadder{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the mark : ");
        int mark = sc.nextInt(); // 55

        if((mark >= 90)&&(mark <= 100)){ // 90 - 100
            System.out.println("A");
        }else if((mark >= 80)&&(mark < 90)){ // 80 - 89
            System.out.println("B");
        } else if ((mark >= 60)&&(mark < 80)) {// 60 - 79
            System.out.println("C");
        } else if ((mark >= 40)&&(mark < 60)) { // 40 - 59
            System.out.println("D");
        } else if (mark >= 35) {
            System.out.println("Pass");
        }else{
            System.out.println("Fail");
        }
    }
}

/*
Nested If
---------
syntax :
-------
   if(condition){
      if(condition){
      }else{
      }
   }else{
   }
*/

class NestedIf{
    public static void main(String[] args) {

        // Third round
        // First -> mark , second -> percentage , third -> Grade

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the mark : ");
        int mark = sc.nextInt();

        if(mark >= 80){
            System.out.println("First round cleared");

            System.out.println("Enter the percentage : ");
            int per = sc.nextInt();
            if(per >= 85){
                System.out.println("Second Round cleared");

                System.out.println("Enter your grade : ");
                char ch = sc.next().charAt(0);
                if((ch == 'A') || (ch == 'B')){
                    System.out.println("you are selected for job");
                }else{
                    System.out.println("Third round not cleared");
                }

            }else{
                System.out.println("Second round not cleared");
            }

        }else{
            System.out.println("First round not cleared");
        }
    }
}

// Switch -> expression
/*
switch(expression){
   case val1 : {
   }
   case val2 : {
   }
   case val3 : {
   }
   default : {
   }
}
*/

class SwitchDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter the number : ");
        int num = sc.nextInt(); // 1
        switch (num){
            case 1:{ // 1==1 -> T
                System.out.println("Monday");
                break;
            }
            case 2:{
                System.out.println("Tuesday");
                break;
            }
            case 3:{
                System.out.println("Wednesday");
                break;
            }
            case 4:{
                System.out.println("Thursday");
                break;
            }
            case 5:{
                System.out.println("Friday");
            }
            case 6:{
                System.out.println("Saturday");
                break;
            }
            case 7:{
                System.out.println("Sunday");
                break;
            }
            default:{
                System.out.println("Not a valid number!!");
            }
        }

    }
}

// Switch -> age >= 18 -> eligible or not eligible -> case , case
// Switch -> vowels , consonent -> case , case
// If else ->