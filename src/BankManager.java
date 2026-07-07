public class BankManager {

    private SavingsAccount account = null;

    // Create Account
    public void createAccount(int accNo, String holder, double balance) {

        if (account != null) {

            System.out.println("❌ Account already exists.");

            return;
        }

        account = new SavingsAccount(accNo, holder, balance);

        System.out.println("✅ Account Created Successfully.");
    }

    // Deposit
    public void deposit(double amount) {

        if (account == null) {

            System.out.println("❌ Create an account first.");

            return;
        }

        account.deposit(amount);
    }

    // Withdraw
    public void withdraw(double amount) {

        if (account == null) {

            System.out.println(" Create an account first.");

            return;
        }

        account.withdraw(amount);
    }

    // Show Balance
    public void showBalance() {

        if (account == null) {

            System.out.println(" Create an account first.");

            return;
        }

        account.showBalance();
    }

    // Transaction History
    public void showTransactions() {

        if (account == null) {

            System.out.println(" Create an account first.");

            return;
        }

        account.transactionHistory();
    }
}