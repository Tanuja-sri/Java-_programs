package com.java.basics;

import java.util.Scanner;

public class RepeatedArray {

    public static void main(String[] args) {

        int i, j, count;
        int[] arr = new int[5];

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter Array Values");

        for(i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }

        

        for(i = 0; i < 5; i++) {

            count = 1;

            
            for(j = 0; j < i; j++) {
                if(arr[i] == arr[j]) {
                    count = 0;
                    break;
                }
            }

            if(count == 0)
                continue;

            
            for(j = i + 1; j < 5; j++) {
                if(arr[i] == arr[j]) {
                    count++;
                }
            }

            if(count > 1) {
                System.out.println(arr[i] + " repeated " + count + " times");
            }
        }
    }
}
