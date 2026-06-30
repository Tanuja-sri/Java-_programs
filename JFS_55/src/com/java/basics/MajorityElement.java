package com.java.basics;
public class MajorityElement {
    public static void main(String[] args) {
        int[] arr = {13, 21, 4, 21, 5, 21, 10, 21, 35};
        int n = arr.length;

        int majority =-1; // default if none found

        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = 0; j < n; j++) {
                if (arr[j] == arr[i]) {
                    count++;
                }
            }
            if (count > n/2) {
                majority = arr[i];
                break;
            }
        }

        if (majority != -1) {
            System.out.println("Majority element is: " + majority);
        } else {
            System.out.println("No majority element found.");
        }
    }
}
