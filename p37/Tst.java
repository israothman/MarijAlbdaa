import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem37Test {
    @Test void copiesIntegersToNumberList() {
        List<Number> dst = new ArrayList<>();
        Copier.copy(List.of(1, 2), dst);
        assertIterableEquals(List.of(1, 2), dst);
    }
    @Test void appendsAfterExisting() {
        List<Object> dst = new ArrayList<>(List.of("x"));
        Copier.copy(List.of("a", "b"), dst);
        assertIterableEquals(List.of("x", "a", "b"), dst);
    }
    @Test void emptySourceNoChange() {
        List<Integer> dst = new ArrayList<>(List.of(1));
        Copier.copy(new ArrayList<Integer>(), dst);
        assertEquals(1, dst.size());
    }
    @Test void nullSourceThrows() {
        assertThrows(NullPointerException.class, () -> Copier.copy(null, new ArrayList<Object>()));
    }
    @Test void nullElementsCopied() {
        List<String> dst = new ArrayList<>();
        Copier.copy(Arrays.asList("a", null), dst);
        assertEquals(2, dst.size());
        assertNull(dst.get(1));
    }
    @Test void immutableDestinationThrows() {
        assertThrows(UnsupportedOperationException.class, () -> Copier.copy(List.of(1), List.<Number>of()));
    }
}
