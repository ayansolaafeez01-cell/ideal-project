import org.junit.Test;

import static org.junit.Assert.*;

public class BankAccountTest {

    @Test
    public void testThatBankAccountCanBeCreated() {
        BankAccount account = new BankAccount("Afeez", "2553466");

        assertTrue(account != null);
    }

    @Test
    public void testThatAccountNameIsCorrect() {
        BankAccount account = new BankAccount("Afeez", "2553466");

        assertEquals("Afeez", account.getAccountName());
    }

    @Test
    public void testThatAccountNumberIsCorrect() {
        BankAccount account = new BankAccount("Afeez", "2553466");

        assertEquals("2553466", account.getAccountNumber());
    }

    @Test
    public void testThatAccountIsActive() {
        BankAccount account = new BankAccount("Afeez", "2553466");

        assertTrue(account.isActive());
    }

    @Test
    public void testThatAccountCanBeDeactivated() {
        BankAccount account = new BankAccount("Afeez", "2553466");

        account.deactivateAccount();

        assertFalse(account.isActive());
    }

    @Test
    public void testThatMoneyCanBeDeposited() {
        BankAccount account = new BankAccount("Afeez");

        account.deposit(5000);

        assertEquals(5000.0, account.getBalance(), 0.001);
    }

    @Test
    public void testThatMoneyCanBeWithdrawn() {
        BankAccount account = new BankAccount("Afeez");

        account.deposit(10000);
        account.withdraw(3000);

        assertEquals(7000.0, account.getBalance(), 0.001);
    }

    @Test
    public void testThatAccountBalanceIsCorrect() {
        BankAccount account = new BankAccount("Afeez");

        account.deposit(20000);

        assertEquals(20000.0, account.getBalance(), 0.001);
    }
}
