package com.realestate.demo;

import java.util.Scanner;

public class practice {
    public static void main(String[]args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter Your Number1: ");
        int n = sc.nextInt();


//        System.out.println("the result is: "   printprime(n,m));
     printprime(n);


    }
    public static void printprime(int n){
        System.out.println("the prime numbers are: ");
        for(int i=2; i<=n; i++){
            if(prime(i)){
                System.out.print(i+", ");
            }
        }
    }
    public static Boolean prime(int l){
     for(int i=2; i*i<=l; i++){
         if(l%i== 0){
             return false;
         }
     }
     return true;
    }
}
