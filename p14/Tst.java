import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
class Problem14Test {
    @Test void monthlyEndDate() {
        assertEquals(LocalDate.of(2027, 2, 14), new MonthlySubscription(LocalDate.of(2027, 1, 15)).endDate());
    }
    @Test void monthlyEndOfMonthClamp() {
        assertEquals(LocalDate.of(2027, 2, 27), new MonthlySubscription(LocalDate.of(2027, 1, 31)).endDate());
    }
    @Test void annualEndDateAndLeapYear() {
        assertEquals(LocalDate.of(2027, 12, 31), new AnnualSubscription(LocalDate.of(2027, 1, 1)).endDate());
        assertEquals(LocalDate.of(2028, 2, 29), new AnnualSubscription(LocalDate.of(2027, 3, 1)).endDate());
    }
    @Test void activeOnBoundaries() {
        Subscription s = new MonthlySubscription(LocalDate.of(2027, 1, 15));
        assertFalse(s.activeOn(LocalDate.of(2027, 1, 14)));
        assertTrue(s.activeOn(LocalDate.of(2027, 1, 15)));
        assertTrue(s.activeOn(LocalDate.of(2027, 2, 14)));
        assertFalse(s.activeOn(LocalDate.of(2027, 2, 15)));
    }
    @Test void nullInputs() {
        assertThrows(IllegalArgumentException.class, () -> new MonthlySubscription(null));
        assertThrows(IllegalArgumentException.class, () -> new AnnualSubscription(null));
        assertThrows(NullPointerException.class, () -> new AnnualSubscription(LocalDate.of(2027, 1, 1)).activeOn(null));
    }
}
