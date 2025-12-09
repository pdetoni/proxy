public class BankAccount implements Account {

    private double balance;

    public BankAccount(double balance) {
        this.balance = balance;
    }

    @Override
    public String withdraw(String user, double amount) {
        if (amount > balance) {
            return "Insufficient funds.";
        }
        balance -= amount;
        return "Withdrawal of $" + amount + " completed. Remaining balance: $" + balance;
    }
}