import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BankAccountProxyTest {

    @Test
    void shouldAllowAuthorizedUserToWithdraw() {
        Account account = new BankAccountProxy(500.0, "Alice", "John");

        String result = account.withdraw("Alice", 100.0);

        assertTrue(result.contains("Withdrawal of $100.0 completed"));
    }

    @Test
    void shouldDenyUnauthorizedUser() {
        Account account = new BankAccountProxy(500.0, "Alice", "John");

        String result = account.withdraw("Bob", 100.0);

        assertEquals("Access denied for user: Bob", result);
    }

    @Test
    void shouldNotAllowWithdrawalExceedingBalance() {
        Account account = new BankAccountProxy(300.0, "Alice");

        String result = account.withdraw("Alice", 500.0);

        assertEquals("Insufficient funds.", result);
    }
}
