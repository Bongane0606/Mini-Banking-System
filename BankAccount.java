public abstract class BankAccount implements Transactable {
    private String accountNumber;
    private String ownerName;
    private double balance;

    BankAccount(String accountNumber, String ownerName, double balance) {
        this.accountNumber = accountNumber;
        this.ownerName = ownerName;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getOwnerName() {
        return ownerName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println(ownerName + " deposited R" + amount);
        } else {
            System.out.println("Invalid deposit amount");
        }
    }

    public void showBalance() {
        System.out.println("Account: " + ownerName + " | Balance: R" + balance);
    }
                                                                                                                                                                                                   
    protected void updateBalance(double amount){
        balance = balance + amount;
    }

    @Override
    public abstract void withdraw(double amount);
} 