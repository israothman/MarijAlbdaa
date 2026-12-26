// Problem5Reference.java (Java 17)
import java.math.*;
abstract class BankAccount  {
    private BigDecimal balance=BigDecimal.ZERO;
    public BigDecimal balance() {
        return balance;
    }
    public void deposit(BigDecimal amount) {
        valid(amount);
        balance=balance.add(amount);
    }
    public void withdraw(BigDecimal amount) {
        valid(amount);
        if(balance.compareTo(amount)<0)throw new IllegalStateException("insufficient");
        balance=balance.subtract(amount);
    }
    private static void valid(BigDecimal a) {
        if(a==null||a.signum()<=0)throw new IllegalArgumentException("positive amount required");
    }
}
class SavingAccount extends BankAccount  {
}
class CurrentAccount extends BankAccount  {
}