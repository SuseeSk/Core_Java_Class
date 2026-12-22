package com.ArrayDemo;

import java.util.Scanner;

public class UserInputDemo {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int [][] arr = new int[2][2];

        System.out.println("Enter your array elements : ");
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                arr[i][j] = sc.nextInt();
            }
            System.out.println();
        }

        System.out.println("\nYour Array Elements : ");
        for(int [] temp : arr){
            for(int val : temp){
                System.out.print(val + " ");
            }
            System.out.println();
        }

    }
}
