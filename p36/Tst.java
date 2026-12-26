import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem36Test {
    @Test void processesEachInOrder() {
        PaymentMethod a = x -> "A" + x, b = x -> "B" + x;
        assertIterableEquals(List.of("A10", "B10"), PaymentBatch.process(List.of(a, b), new BigDecimal("10")));
    }
    @Test void emptyListGivesEmpty() {
        assertTrue(PaymentBatch.process(List.of(), BigDecimal.ONE).isEmpty());
    }
    @Test void zeroAmountRejected() {
        assertThrows(IllegalArgumentException.class, () -> PaymentBatch.process(List.of(), BigDecimal.ZERO));
    }
    @Test void negativeAndNullAmountRejected() {
        assertThrows(IllegalArgumentException.class, () -> PaymentBatch.process(List.of(), new BigDecimal("-0.01")));
        assertThrows(IllegalArgumentException.class, () -> PaymentBatch.process(List.of(), null));
    }
    @Test void smallestPositiveAccepted() {
        int[] calls = {0};
        PaymentMethod m = x -> { calls[0]++; return "ok"; };
        assertEquals(1, PaymentBatch.process(List.of(m), new BigDecimal("0.01")).size());
        assertEquals(1, calls[0]);
    }
    @Test void paymentExceptionPropagates() {
        PaymentMethod bad = x -> { throw new IllegalStateException(); };
        assertThrows(IllegalStateException.class, () -> PaymentBatch.process(List.of(bad), BigDecimal.TEN));
    }
}
