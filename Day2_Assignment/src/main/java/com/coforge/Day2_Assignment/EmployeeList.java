package com.coforge.Day2_Assignment;

import java.util.Scanner;

class Employee {

    int id;
    String name;
    double salary;
    String address;

    // Parameterized Constructor
    Employee(int id, String name, double salary, String address) {
        this.id = id;
        this.name = name;
        this.salary = salary;
        this.address = address;
    }

    // Display Employee Details
    void display() {
        System.out.println("Employee ID : " + id);
        System.out.println("Name        : " + name);
        System.out.println("Salary      : " + salary);
        System.out.println("Address     : " + address);
        System.out.println("----------------------------");
    }
}

public class EmployeeList {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Employee[] emp = new Employee[10];

        System.out.println("Enter details of 10 employees:");

        for (int i = 0; i < emp.length; i++) {

            System.out.println("\nEmployee " + (i + 1));

            System.out.print("Enter Employee ID: ");
            int id = sc.nextInt();
            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Salary: ");
            double salary = sc.nextDouble();
            sc.nextLine();

            System.out.print("Enter Address: ");
            String address = sc.nextLine();

            emp[i] = new Employee(id, name, salary, address);
        }

        System.out.println("\n******** Employee Details ********");

        for (Employee e : emp) {
            e.display();
        }

        sc.close();
    }
}