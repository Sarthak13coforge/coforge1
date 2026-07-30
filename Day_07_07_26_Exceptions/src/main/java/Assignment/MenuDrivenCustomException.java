package Assignment;

import java.util.Scanner;

public class MenuDrivenCustomException {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n===== MENU =====");
            System.out.println("1. Check Student Marks (Invalid Marks Exception");
            System.out.println("2. Withdraw Money (InsufficientBalanceException)");
            System.out.println("3. Password Check (PasswordMismatchException)");
            System.out.println("4. Email Validation (InvalidEmailException)");
            System.out.println("5. Purchase Product (StockOutException)");
            System.out.println("6. Exit");

            System.out.print("Enter Choice : ");
            int choice = sc.nextInt();

            try {

                switch (choice) {

                    case 1:

                        System.out.print("Enter Name : ");
                        String name = sc.next();

                        System.out.print("Enter Marks : ");
                        int marks = sc.nextInt();

                        Student s = new Student(name, marks);
                        s.display();
                        break;

                    case 2:

                        BankAccount b = new BankAccount();

                        System.out.print("Enter Withdraw Amount : ");
                        int amount = sc.nextInt();

                        b.withdraw(amount);
                        break;

                    case 3:

                        Login l = new Login();

                        System.out.print("Enter Password : ");
                        String p1 = sc.next();

                        System.out.print("Confirm Password : ");
                        String p2 = sc.next();

                        l.checkPassword(p1, p2);
                        break;

                    case 4:

                        Email e = new Email();

                        System.out.print("Enter Email : ");
                        String email = sc.next();

                        e.checkEmail(email);
                        break;

                    case 5:

                        Product p = new Product();

                        System.out.print("Enter Quantity : ");
                        int qty = sc.nextInt();

                        p.purchase(qty);
                        break;

                    case 6:

                        System.exit(0);

                    default:

                        System.out.println("Invalid Choice");

                }

            } catch (Exception e) {

                System.out.println("Exception : " + e.getMessage());

            }

        }

    
	}

}
