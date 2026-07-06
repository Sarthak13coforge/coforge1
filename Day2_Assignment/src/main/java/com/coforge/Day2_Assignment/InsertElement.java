package com.coforge.Day2_Assignment;
import java.util.Scanner;

public class InsertElement {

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

        // Input element and position
        System.out.print("Enter the element to insert: ");
        int element = sc.nextInt();

        System.out.print("Enter the position (0 to " + n + "): ");
        int pos = sc.nextInt();

        if (pos < 0 || pos > n) {
            System.out.println("Invalid Position");
        } else {

            int[] newArr = new int[n + 1];

            // Copy elements before the position
            for (int i = 0; i < pos; i++) {
                newArr[i] = arr[i];
            }

            // Insert the new element
            newArr[pos] = element;

            // Copy remaining elements
            for (int i = pos; i < n; i++) {
                newArr[i + 1] = arr[i];
            }

            // Display the new array
            System.out.println("Array after insertion:");

            for (int i = 0; i < newArr.length; i++) {
                System.out.print(newArr[i] + " ");
            }
        }

        sc.close();
    }
}