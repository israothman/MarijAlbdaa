import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
class Problem5Test {
    static BigDecimal d(String s) { return new BigDecimal(s); }
    @Test void depositAndWithdraw() {
        BankAccount a = new SavingAccount();
        a.deposit(d("100.50"));
        a.withdraw(d("40.25"));
        assertEquals(0, d("60.25").compareTo(a.balance()));
    }
    @Test void withdrawExactBalanceAllowed() {
        BankAccount a = new CurrentAccount();
        a.deposit(d("10"));
        a.withdraw(d("10"));
        assertEquals(0, a.balance().signum());
    }
    @Test void overdrawFailsAndBalanceUnchanged() {
        BankAccount a = new SavingAccount();
        a.deposit(d("10"));
        assertThrows(IllegalStateException.class, () -> a.withdraw(d("10.01")));
        assertEquals(0, d("10").compareTo(a.balance()));
    }
    @Test void invalidAmounts() {
        BankAccount a = new CurrentAccount();
        assertThrows(IllegalArgumentException.class, () -> a.deposit(null));
        assertThrows(IllegalArgumentException.class, () -> a.deposit(BigDecimal.ZERO));
        assertThrows(IllegalArgumentException.class, () -> a.deposit(d("-1")));
        assertThrows(IllegalArgumentException.class, () -> a.withdraw(d("0")));
        assertEquals(0, a.balance().signum());
    }
    @Test void newAccountEmpty() {
        assertEquals(BigDecimal.ZERO, new SavingAccount().balance());
    }
}
