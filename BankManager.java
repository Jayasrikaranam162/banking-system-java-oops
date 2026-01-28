import java.util.ArrayList;

public class BankManager {

    public static void main(String[] args) {

        ArrayList<BankAccount> accounts = new ArrayList<>();

        // Create accounts
        BankAccount savings = new SavingsAccount("12345", "Jayasri", 0.02);
        BankAccount checking = new CheckingAccount("67890", "Jayasri", 500.00);

        // Add to list (Polymorphism)
        accounts.add(savings);
        accounts.add(checking);

        // Transactions
        savings.deposit(200);
        checking.withdraw(100); // overdraft

        // Apply interest (casting)
        if (savings instanceof SavingsAccount) {
            ((SavingsAccount) savings).applyInterest();
        }

        // Display details
        System.out.println("\n--- Account Details ---");
        for (BankAccount account : accounts) {
            System.out.println(account.getAccountDetails());
        }
    }
}
