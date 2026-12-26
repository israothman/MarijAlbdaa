import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem31Test {
    record Emp(BigDecimal salary) implements Employee { }
    static Emp e(String s) { return new Emp(new BigDecimal(s)); }
    @Test void sumsSalaries() {
        assertEquals(new BigDecimal("300.75"), Payroll.total(List.of(e("100.50"), e("200.25"))));
    }
    @Test void emptyIsZero() {
        assertEquals(BigDecimal.ZERO, Payroll.total(List.of()));
    }
    @Test void keepsScaleExactly() {
        assertEquals(new BigDecimal("0.30"), Payroll.total(List.of(e("0.10"), e("0.20"))));
    }
    @Test void nullListThrows() {
        assertThrows(NullPointerException.class, () -> Payroll.total(null));
    }
    @Test void nullSalaryThrows() {
        assertThrows(NullPointerException.class, () -> Payroll.total(List.of(new Emp(null))));
    }
    @Test void negativeSalaryReducesTotal() {
        assertEquals(0, Payroll.total(List.of(e("5"), e("-5"))).compareTo(BigDecimal.ZERO));
    }
}
