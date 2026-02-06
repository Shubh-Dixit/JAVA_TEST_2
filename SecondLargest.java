package org.example.test2;

import java.util.Scanner;

public class SecondLargest {
    public static int findSecondLargest(int[] arr){
        if(arr.length < 2){
            System.out.println("Array must have at least 2 elements");
            return -1;
        }
        int first = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        for (int i = 0; i < arr.length; i++) {
            if(arr[i] > first){
                second = first;
                first = arr[i];
            } else if(arr[i] > second && arr[i] != first){
                second = arr[i];
            }
        }
        if(second == Integer.MIN_VALUE){
            System.out.println("No second largest element found");
            return -1;
        }
        
        return second;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        int[] arr=new int[n];
        for (int i = 0; i < n; i++) {
            arr[i]=sc.nextInt();
        }
        System.out.println(findSecondLargest(arr));
    }
}
