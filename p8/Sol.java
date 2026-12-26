// Problem8Reference.java (Java 17)
import java.math.*;
interface PaymentMethod  {
    String pay(BigDecimal amount);
}
class CreditCard implements PaymentMethod  {
    public String pay(BigDecimal a) {
        check(a);
        return "CARD:"+a;
    }
    private void check(BigDecimal a) {
        if(a==null||a.signum()<=0)throw new IllegalArgumentException();
    }
}
class BankTransfer implements PaymentMethod  {
    public String pay(BigDecimal a) {
        if(a==null||a.signum()<=0)throw new IllegalArgumentException();
        return "TRANSFER:"+a;
    }
}
class PaymentProcessor  {
    String process(PaymentMethod m,BigDecimal a) {
        return m.pay(a);
    }
}