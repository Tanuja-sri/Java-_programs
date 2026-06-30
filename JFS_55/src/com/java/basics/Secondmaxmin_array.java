package com.java.basics;

public class Secondmaxmin_array {

    public static void main(String[] args) {
        
        int[] arr = {21, 13, 4, 5, 10, 35};
        
        int max = arr[0];
        int min = arr[0];
        
        
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i];
            }
            if (arr[i] < min) {
                min = arr[i];
            }
        }
        
        int sec_max = Integer.MIN_VALUE;
        int sec_min = Integer.MAX_VALUE;
        
       
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != max && arr[i] > sec_max) {
                sec_max = arr[i];
            }
            if (arr[i] != min && arr[i] < sec_min) {
                sec_min = arr[i];
            }
        }
        
        System.out.println("Second maximum element: " + sec_max);
        System.out.println("Second minimum element: " + sec_min);
    }
}
