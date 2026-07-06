package com.coforge.Day2_Assignment;
import java.util.Scanner;

public class DeleteElement {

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

        // Input index to delete
        System.out.print("Enter the index to delete (0 to " + (n - 1) + "): ");
        int index = sc.nextInt();

        if (index < 0 || index >= n) {
            System.out.println("Invalid Index");
        } else {

            int[] newArr = new int[n - 1];

            // Copy elements before the index
            for (int i = 0; i < index; i++) {
                newArr[i] = arr[i];
            }

            // Copy elements after the index
            for (int i = index + 1; i < n; i++) {
                newArr[i - 1] = arr[i];
            }

            // Display the new array
            System.out.println("Array after deletion:");

            for (int i = 0; i < newArr.length; i++) {
                System.out.print(newArr[i] + " ");
            }
        }

        sc.close();
    }
}