import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;

class Problem45Test {
    record E(String export) implements Exportable {}
    @Test void copiesAllToDest() {
        List<Exportable> d = new ArrayList<>();
        ExportService.<E>exportAll(d, List.of(new E("a"), new E("b")));
        assertEquals(2, d.size());
        assertEquals("b", d.get(1).export());
    }
    @Test void destToObjectList() {
        List<Object> d = new ArrayList<>(List.of("x"));
        ExportService.<E>exportAll(d, List.of(new E("a")));
        assertEquals(List.of("x", new E("a")), d);
    }
    @Test void emptySourceNoChange() {
        List<Exportable> d = new ArrayList<>();
        ExportService.<E>exportAll(d, new ArrayList<E>());
        assertTrue(d.isEmpty());
    }
    @Test void nullSourceThrowsNpe() {
        assertThrows(NullPointerException.class, () -> ExportService.<E>exportAll(new ArrayList<Exportable>(), null));
    }
    @Test void immutableDestThrows() {
        assertThrows(UnsupportedOperationException.class, () -> ExportService.<E>exportAll(List.<Exportable>of(), List.of(new E("a"))));
    }
}
