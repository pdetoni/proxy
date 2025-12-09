import java.util.Arrays;
import java.util.List;

public class BankAccountProxy implements Account {

    private BankAccount bankAccount;
    private List<String> authorizedUsers;

    public BankAccountProxy(double initialBalance, String... authorizedUsers) {
        this.bankAccount = new BankAccount(initialBalance);
        this.authorizedUsers = Arrays.asList(authorizedUsers);
    }

    @Override
    public String withdraw(String user, double amount) {
        if (!authorizedUsers.contains(user)) {
            return "Access denied for user: " + user;
        }
        return bankAccount.withdraw(user, amount);
    }
}