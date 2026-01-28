public class CheckingAccount extends BankAccount {

    private double overdraftLimit;

    public CheckingAccount(String accountNumber, String accountHolderName, double overdraftLimit) {
        super(accountNumber, accountHolderName);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("Withdrawal amount must be positive.");
            return;
        }

        if (getBalance() - amount < -overdraftLimit) {
            System.out.println("Overdraft limit exceeded.");
            return;
        }

        setBalance(getBalance() - amount);

        if (getBalance() < 0) {
            System.out.println("Overdraft used. Current balance: $" + getBalance());
        }
    }

    @Override
    public String getAccountDetails() {
        return "Checking Account #" + getAccountNumber()
                + ", Balance: $" + String.format("%.2f", getBalance())
                + ", Limit: $" + overdraftLimit;
    }
}
