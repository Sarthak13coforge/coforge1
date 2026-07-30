package Assignment;

public class BankAccount {

    int balance = 10000;

    void withdraw(int amount) throws InsufficientBalanceException {

        if (amount > balance) {
            throw new InsufficientBalanceException("Insufficient Balance");
        }

        balance -= amount;

        System.out.println("Remaining Balance : " + balance);
    }
}