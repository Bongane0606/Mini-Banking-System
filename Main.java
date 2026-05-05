public class Main {
    public static void main(String[] args) {
        SavingsAccount savings = new SavingsAccount("SA001", "Alice Smith", 1000);
        CurrentAccount current = new CurrentAccount("CA001", "Bob Jones", 100, 500);
        
        BankAccount[] accounts = {savings, current};
        
        showAllBalances(accounts);
        
        for (BankAccount account : accounts) {
            System.out.println("\n--- " + account.getClass().getSimpleName() + " ---");
            account.deposit(200);
            account.showBalance();
        }
        
        for (BankAccount account : accounts) {
            System.out.println("\n" + account.getClass().getSimpleName() + ":");
            account.withdraw(200);
            account.showBalance();
        }
        
        savings.withdraw(700);
        savings.showBalance();
        
        current.withdraw(700);
        current.showBalance();
   
        current.withdraw(200);
        current.showBalance();
        
        savings.withdraw(-50);
        current.withdraw(-50);
    
        showAllBalances(accounts);
    }
    
    private static void showAllBalances(BankAccount[] accounts) {
        for (BankAccount account : accounts) {
            System.out.println(account.getClass().getSimpleName() + 
                             " [" + account.getAccountNumber() + "] - " +
                             "Owner: " + account.getOwnerName());
            account.showBalance();
        }
    }
}