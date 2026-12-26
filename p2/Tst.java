import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
class Problem2Test {
    static BigDecimal d(String s) { return new BigDecimal(s); }
    @Test void individualSalaries() {
        assertEquals(0, d("3000.50").compareTo(new FullTimeEmployee("a", d("3000.50")).calculateSalary()));
        assertEquals(0, d("125").compareTo(new PartTimeEmployee("b", d("12.5"), 10).calculateSalary()));
    }
    @Test void totalMixed() {
        EmployeeManager m = new EmployeeManager();
        m.add(new FullTimeEmployee("a", d("1000")));
        m.add(new PartTimeEmployee("b", d("20"), 5));
        m.add(new FullTimeEmployee("c", d("0.25")));
        assertEquals(0, d("1100.25").compareTo(m.total()));
    }
    @Test void emptyTotalIsZero() {
        assertEquals(0, BigDecimal.ZERO.compareTo(new EmployeeManager().total()));
    }
    @Test void boundaryZeroValues() {
        assertEquals(0, new PartTimeEmployee("p", d("10"), 0).calculateSalary().signum());
        assertEquals(0, new FullTimeEmployee("f", BigDecimal.ZERO).calculateSalary().signum());
    }
    @Test void invalidInput() {
        assertThrows(IllegalArgumentException.class, () -> new FullTimeEmployee("a", d("-1")));
        assertThrows(IllegalArgumentException.class, () -> new PartTimeEmployee("a", d("1"), -1));
        assertThrows(IllegalArgumentException.class, () -> new PartTimeEmployee("a", d("-1"), 1));
        assertThrows(IllegalArgumentException.class, () -> new FullTimeEmployee(" ", d("1")));
        assertThrows(NullPointerException.class, () -> new EmployeeManager().add(null));
    }
}
