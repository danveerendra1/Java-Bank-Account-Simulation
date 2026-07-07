public class SavingsAccount extends Account {

    public SavingsAccount(int accountNumber,
                          String accountHolder,
                          double balance) {

        super(accountNumber, accountHolder, balance);
    }

    @Override
    public void withdraw(double amount) {

        if (balance - amount < 500) {

            System.out.println(" Minimum Balance of 500 rupees Required.");

            return;
        }

        super.withdraw(amount);
    }
}