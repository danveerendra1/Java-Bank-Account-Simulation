import java.util.ArrayList;

public class Account {

    protected int accountNumber;
    protected String accountHolder;
    protected double balance;
    protected ArrayList<String> transactions = new ArrayList<>();

    public Account(int accountNumber, String accountHolder, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolder = accountHolder;
        this.balance = balance;
        transactions.add("Account Created with Balance : " + balance);
    }

    public void deposit(double amount) {

        if (amount <= 0) {
            System.out.println(" Invalid Amount!");
            return;
        }

        balance += amount;

        transactions.add("Deposited : " + amount);

        System.out.println(" Deposit Successful.");
    }

    public void withdraw(double amount) {

        if (amount <= 0) {
            System.out.println(" Invalid Amount!");
            return;
        }

        if (amount > balance) {
            System.out.println(" Insufficient Balance.");
            return;
        }

        balance -= amount;

        transactions.add("Withdrawn : " + amount);

        System.out.println(" Withdrawal Successful.");
    }

    public void showBalance() {

        System.out.println("\nCurrent Balance : " + balance);
    }

    public void transactionHistory() {

        System.out.println("\n========== Transaction History ==========");

        for (String t : transactions) {

            System.out.println(t);
        }

        System.out.println("=========================================");
    }
}