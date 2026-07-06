package com.coforge.Day2_Assignment;
import java.util.Scanner;

public class MergeTwoSortedArrays {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Input first array
        System.out.print("Enter size of first array: ");
        int n1 = sc.nextInt();

        int[] arr1 = new int[n1];

        System.out.println("Enter " + n1 + " sorted elements:");
        for (int i = 0; i < n1; i++) {
            arr1[i] = sc.nextInt();
        }

        // Input second array
        System.out.print("Enter size of second array: ");
        int n2 = sc.nextInt();

        int[] arr2 = new int[n2];

        System.out.println("Enter " + n2 + " sorted elements:");
        for (int i = 0; i < n2; i++) {
            arr2[i] = sc.nextInt();
        }

        // Merge arrays
        int[] merged = new int[n1 + n2];

        int i = 0, j = 0, k = 0;

        while (i < n1 && j < n2) {

            if (arr1[i] <= arr2[j]) {
                merged[k++] = arr1[i++];
            } else {
                merged[k++] = arr2[j++];
            }
        }

        // Copy remaining elements of first array
        while (i < n1) {
            merged[k++] = arr1[i++];
        }

        // Copy remaining elements of second array
        while (j < n2) {
            merged[k++] = arr2[j++];
        }

        // Display merged array
        System.out.println("Merged Sorted Array:");

        for (int x : merged) {
            System.out.print(x + " ");
        }

        sc.close();
    }
}