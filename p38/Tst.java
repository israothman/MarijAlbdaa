import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem38Test {
    @Test void rendersInOrder() {
        Report a = () -> "A", b = () -> "B";
        assertIterableEquals(List.of("A", "B"), ReportCollector.render(List.of(a, b)));
    }
    @Test void emptyCollection() {
        assertTrue(ReportCollector.render(new HashSet<Report>()).isEmpty());
    }
    @Test void duplicatesRenderedTwice() {
        Report a = () -> "A";
        assertEquals(2, ReportCollector.render(List.of(a, a)).size());
    }
    @Test void nullCollectionThrows() {
        assertThrows(NullPointerException.class, () -> ReportCollector.render(null));
    }
    @Test void nullElementThrows() {
        assertThrows(NullPointerException.class, () -> ReportCollector.render(Arrays.asList((Report) null)));
    }
    @Test void resultIsImmutable() {
        List<String> r = ReportCollector.render(List.of(() -> "A"));
        assertThrows(UnsupportedOperationException.class, () -> r.add("x"));
    }
}
