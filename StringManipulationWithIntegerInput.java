package org.example.test2;

import java.util.Scanner;

public class StringManipulationWithIntegerInput {
    public static void manipulateString(int n, String str){
        System.out.println((str.repeat(n).length()));
        System.out.println(str.repeat(n).toUpperCase());
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        String str= sc.nextLine();
        int n= sc.nextInt();
        manipulateString(n,str);
    }
}
