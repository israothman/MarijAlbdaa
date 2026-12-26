import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;

class Problem44Test {
    record R(String key, String value) implements DataRecord {}
    @Test void readsKeyValues() {
        Map<String,String> m = DataImporter.read(List.of(new R("a", "1"), new R("b", "2")));
        assertEquals(Map.of("a", "1", "b", "2"), m);
    }
    @Test void duplicateKeyLastWins() {
        Map<String,String> m = DataImporter.read(List.of(new R("a", "1"), new R("a", "9")));
        assertEquals(1, m.size());
        assertEquals("9", m.get("a"));
    }
    @Test void preservesInsertionOrder() {
        Map<String,String> m = DataImporter.read(List.of(new R("z", "1"), new R("a", "2"), new R("m", "3")));
        assertIterableEquals(List.of("z", "a", "m"), new ArrayList<>(m.keySet()));
    }
    @Test void emptyInputEmptyMap() {
        assertTrue(DataImporter.read(new ArrayList<R>()).isEmpty());
    }
    @Test void nullListThrowsNpe() {
        assertThrows(NullPointerException.class, () -> DataImporter.read(null));
    }
    @Test void nullElementThrowsNpe() {
        assertThrows(NullPointerException.class, () -> DataImporter.read(Arrays.asList(new R("a", "1"), null)));
    }
}
