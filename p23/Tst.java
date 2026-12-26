import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem23Test {
    @Test void sortsAscending() {
        Result<Integer> r = new Result<>();
        r.add(3); r.add(1); r.add(2);
        assertIterableEquals(List.of(1, 2, 3), r.sorted());
    }
    @Test void emptySortedIsEmpty() {
        assertTrue(new Result<String>().sorted().isEmpty());
    }
    @Test void duplicatesKept() {
        Result<String> r = new Result<>();
        r.add("b"); r.add("a"); r.add("b");
        assertIterableEquals(List.of("a", "b", "b"), r.sorted());
    }
    @Test void addNullThrows() {
        Result<String> r = new Result<>();
        assertThrows(NullPointerException.class, () -> r.add(null));
        assertEquals(0, r.sorted().size());
    }
    @Test void sortedIsSnapshotAndImmutable() {
        Result<Integer> r = new Result<>();
        r.add(2);
        List<Integer> s = r.sorted();
        r.add(1);
        assertEquals(1, s.size());
        assertThrows(UnsupportedOperationException.class, () -> s.add(9));
        assertIterableEquals(List.of(1, 2), r.sorted());
    }
}
