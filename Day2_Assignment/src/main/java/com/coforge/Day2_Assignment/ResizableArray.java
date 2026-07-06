package com.coforge.Day2_Assignment;
import java.util.Scanner;

public class ResizableArray {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int capacity = 5;
        int[] arr = new int[capacity];
        int size = 0;

        while (true) {

            System.out.println("\n----- MENU -----");
            System.out.println("1. Insert Element");
            System.out.println("2. Display Array");
            System.out.println("3. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    // Increase array size if full
                    if (size == capacity) {

                        capacity = capacity * 2;

                        int[] newArr = new int[capacity];

                        for (int i = 0; i < size; i++) {
                            newArr[i] = arr[i];
                        }

                        arr = newArr;

                        System.out.println("Array size increased to " + capacity);
                    }

                    System.out.print("Enter element: ");
                    arr[size] = sc.nextInt();
                    size++;
                    break;

                case 2:
                    System.out.println("Array Elements:");

                    for (int i = 0; i < size; i++) {
                        System.out.print(arr[i] + " ");
                    }

                    System.out.println();
                    break;

                case 3:
                    System.out.println("Program Ended.");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}