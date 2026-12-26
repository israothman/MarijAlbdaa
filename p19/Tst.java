import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
class Problem19Test {
    @Test void sumIntegers() {
        assertEquals(60.0, new TransactionProcessor<Integer>().sum(List.of(10, 20, 30)), 1e-9);
    }
    @Test void sumDoublesAndNegatives() {
        assertEquals(1.5, new TransactionProcessor<Double>().sum(List.of(2.0, -0.5)), 1e-9);
    }
    @Test void emptySumIsZero() {
        assertEquals(0.0, new TransactionProcessor<Integer>().sum(List.of()), 0.0);
    }
    @Test void average() {
        assertEquals(20.0, new TransactionProcessor<Integer>().average(List.of(10, 20, 30)), 1e-9);
        assertEquals(7.0, new TransactionProcessor<Long>().average(Set.of(7L)), 1e-9);
    }
    @Test void invalidInput() {
        TransactionProcessor<Integer> p = new TransactionProcessor<>();
        assertThrows(IllegalArgumentException.class, () -> p.average(List.of()));
        assertThrows(NullPointerException.class, () -> p.sum(null));
        assertThrows(NullPointerException.class, () -> p.average(null));
    }
}
