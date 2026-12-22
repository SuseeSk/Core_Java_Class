package com.ArrayDemo;

public class MultiDemo {
    public static void main(String[] args) {
        int [][] arr = {
                {1,2,4},
                {4,5,6},
                {7,8,9}
        };

//        System.out.println(arr[0][2]);
//        System.out.println(arr[1][1]);

        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length;j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("\nFor Each Loop : ");
        for(int[] temp : arr){
            for(int val : temp){
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
