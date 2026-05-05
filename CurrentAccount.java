public class CurrentAccount extends BankAccount {
    
    private double overdraftLimit;
    double fees;
    double interest;

    public CurrentAccount(String accountNumber, String ownerName, double balance, double overdraftLimit) {
        super(accountNumber, ownerName, balance);
        this.overdraftLimit = overdraftLimit;
    }
    
    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("invalid withdrawal");
            return;
        }
        double newBalance = getBalance() - amount;
        if (newBalance >= -overdraftLimit) {
            updateBalance(-amount);
            System.out.println("success: withdrawal approved");
            System.out.println("New balance: " + getBalance());
        } else {
            System.out.println("Overdraft limit exceeded");
            System.out.println("Your overdraft limit is: -" + overdraftLimit);
            System.out.println("Attempted new balance: " + newBalance);
        }
    }
}