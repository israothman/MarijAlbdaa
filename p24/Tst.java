import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem24Test {
    @Test void sumsIntegers() {
        assertEquals(6.0, new PriceCalculator<Integer>().total(List.of(1, 2, 3)), 1e-9);
    }
    @Test void sumsDoubles() {
        assertEquals(4.0, new PriceCalculator<Double>().total(List.of(1.5, 2.5)), 1e-9);
    }
    @Test void emptyIsZero() {
        assertEquals(0.0, new PriceCalculator<Long>().total(List.of()), 0.0);
    }
    @Test void negativeValuesAllowed() {
        assertEquals(-1.0, new PriceCalculator<Integer>().total(List.of(5, -6)), 1e-9);
    }
    @Test void nullListThrows() {
        assertThrows(NullPointerException.class, () -> new PriceCalculator<Integer>().total(null));
    }
    @Test void nullElementThrows() {
        assertThrows(NullPointerException.class, () -> new PriceCalculator<Integer>().total(Arrays.asList(1, null)));
    }
}
