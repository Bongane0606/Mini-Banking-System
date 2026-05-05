public class SavingsAccount extends BankAccount{

    public SavingsAccount(String accountNumber, String ownerName, double balance){
        super(accountNumber, ownerName, balance);
    }

    @Override
    public void withdraw(double amount){
        if(amount<= 0){
            System.out.println("Invalid withdrawal amount");
        } else if(getBalance() >= amount) {
            updateBalance(-amount);
            System.out.println("Successful withdrawal of: " + amount);
        } else {
            System.out.println("Insufficient funds");
        }
    }
}