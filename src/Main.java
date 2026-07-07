import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static BankManager manager = new BankManager();

    public static void main(String[] args) {

        int choice;

        while (true) {

            System.out.println("\n==========================================");
            System.out.println("       BANK ACCOUNT SIMULATION");
            System.out.println("==========================================");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Check Balance");
            System.out.println("5. Transaction History");
            System.out.println("6. Exit");
            System.out.println("==========================================");
            System.out.print("Enter Your Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter Account Number: ");
                    int accNo = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Account Holder Name: ");
                    String holder = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    manager.createAccount(accNo, holder, balance);

                    break;

                case 2:

                    System.out.print("Enter Deposit Amount: ");
                    double deposit = sc.nextDouble();

                    manager.deposit(deposit);

                    break;

                case 3:

                    System.out.print("Enter Withdrawal Amount: ");
                    double withdraw = sc.nextDouble();

                    manager.withdraw(withdraw);

                    break;

                case 4:

                    manager.showBalance();

                    break;

                case 5:

                    manager.showTransactions();

                    break;

                case 6:

                    System.out.println("\n==========================================");
                    System.out.println("   Thank You for Using Bank Simulator");
                    System.out.println("==========================================");

                    sc.close();

                    System.exit(0);

                default:

                    System.out.println(" Invalid Choice!");

            }

        }

    }

}