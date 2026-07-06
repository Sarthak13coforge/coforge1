package com.coforge.Day2_Assignment;
import java.util.Scanner;

public class CountOccurrences {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input array size
        System.out.print("Enter the size of the array: ");
        int n = sc.nextInt();

        int[] arr = new int[n];

        // Input array elements
        System.out.println("Enter " + n + " elements:");

        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        // Input number to search
        System.out.print("Enter the number to count: ");
        int key = sc.nextInt();

        int count = 0;

        // Count occurrences
        for (int i = 0; i < n; i++) {
            if (arr[i] == key) {
                count++;
            }
        }

        System.out.println(key + " is repeated " + count + " time(s).");

        sc.close();
    }
}