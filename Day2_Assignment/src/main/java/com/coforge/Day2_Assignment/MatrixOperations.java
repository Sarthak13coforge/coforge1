package com.coforge.Day2_Assignment;
import java.util.Scanner;

public class MatrixOperations {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] A = new int[3][3];
        int[][] B = new int[3][3];
        int[][] C = new int[3][3];

        // Input First Matrix
        System.out.println("Enter elements of First Matrix (3x3):");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        // Input Second Matrix
        System.out.println("Enter elements of Second Matrix (3x3):");
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                B[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nMENU");
        System.out.println("1. Addition");
        System.out.println("2. Subtraction");
        System.out.println("3. Multiplication");
        System.out.print("Enter your choice: ");

        int choice = sc.nextInt();

        switch (choice) {

            case 1:
                // Addition
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        C[i][j] = A[i][j] + B[i][j];
                    }
                }

                System.out.println("Addition of Matrices:");
                break;

            case 2:
                // Subtraction
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        C[i][j] = A[i][j] - B[i][j];
                    }
                }

                System.out.println("Subtraction of Matrices:");
                break;

            case 3:
                // Multiplication
                for (int i = 0; i < 3; i++) {
                    for (int j = 0; j < 3; j++) {
                        C[i][j] = 0;
                        for (int k = 0; k < 3; k++) {
                            C[i][j] += A[i][k] * B[k][j];
                        }
                    }
                }

                System.out.println("Multiplication of Matrices:");
                break;

            default:
                System.out.println("Invalid Choice");
                sc.close();
                return;
        }

        // Display Result Matrix
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(C[i][j] + "\t");
            }
            System.out.println();
        }

        sc.close();
    }
}