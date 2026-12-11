import org.junit.Test;

import static org.junit.Assert.*;

public class AccountTest {

    @Test
    public void testThatIhaveAnAccountItIsZero() {
        Account account = new Account();
        assertFalse(account.checkaccount());

    }

    @Test
       public void testThatWhen_IDeposit5000_MyBalanceIs5000() {
        Account account = new Account();
        account.deposit(5000);

        assertEquals(5000, account.getBalance());
    }

    @Test
    public void testThatIWithdraw2000_MyBalanceIs3000() {
        Account account = new Account();
        account.deposit(5000);
        account.withdraw(2000);
        assertEquals(3000, account.getBalance());
    }

    @Test
    public void testThatAccountBalanceIs3000_whenIWithdraw4000_BalanceStays3000() {

        Account account = new Account();
        account.deposit(3000);
        account.withdraw(4000);
        assertEquals(3000, account.getBalance());
    }

    @Test
    public void testThatAccountCanReceiveOneMillion() {
        Account account = new Account();
        account.Receive(1000000);
        assertEquals(1000000, account.OneMillion());
    }

    @Test
    public void testThatUserShouldWaitFourOneHour_WhenTypingWrongPassword(){
        Account account = new Account();
        assertTrue(account.wrongPassword());
    }

    @Test
    public void testThatAcountHighestMoneyToSendPerdayIs100k() {
        Account account = new Account();
        account.HighestAmount(100000);
        assertEquals(100000, account.moneysendperday());
    }
}






