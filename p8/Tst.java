import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
class Problem8Test {
    static BigDecimal d(String s) { return new BigDecimal(s); }
    @Test void cardPayment() {
        assertEquals("CARD:12.50", new CreditCard().pay(d("12.50")));
    }
    @Test void transferPayment() {
        assertEquals("TRANSFER:100", new BankTransfer().pay(d("100")));
    }
    @Test void processorDelegatesPolymorphically() {
        PaymentProcessor p = new PaymentProcessor();
        assertEquals("CARD:1", p.process(new CreditCard(), d("1")));
        assertEquals("TRANSFER:2", p.process(new BankTransfer(), d("2")));
        assertEquals("stub:3", p.process(a -> "stub:" + a, d("3")));
    }
    @Test void invalidAmounts() {
        assertThrows(IllegalArgumentException.class, () -> new CreditCard().pay(null));
        assertThrows(IllegalArgumentException.class, () -> new CreditCard().pay(BigDecimal.ZERO));
        assertThrows(IllegalArgumentException.class, () -> new BankTransfer().pay(d("-0.01")));
        assertThrows(IllegalArgumentException.class, () -> new PaymentProcessor().process(new BankTransfer(), null));
    }
    @Test void nullMethod() {
        assertThrows(NullPointerException.class, () -> new PaymentProcessor().process(null, d("1")));
    }
}
