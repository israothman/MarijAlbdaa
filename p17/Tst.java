import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
class Problem17Test {
    @Test void emptyRecord() {
        MedicalRecord<String> r = new MedicalRecord<>();
        assertTrue(r.entries().isEmpty());
        assertFalse(r.latest().isPresent());
    }
    @Test void addAndLatest() {
        MedicalRecord<String> r = new MedicalRecord<>();
        r.add("flu"); r.add("cold");
        assertEquals("cold", r.latest().get());
        assertIterableEquals(List.of("flu", "cold"), r.entries());
    }
    @Test void entriesIsImmutableSnapshot() {
        MedicalRecord<String> r = new MedicalRecord<>();
        r.add("a");
        List<String> e = r.entries();
        assertThrows(UnsupportedOperationException.class, () -> e.add("hack"));
        r.add("b");
        assertEquals(1, e.size());
        assertEquals(2, r.entries().size());
    }
    @Test void nullRejectedAndStateUnchanged() {
        MedicalRecord<String> r = new MedicalRecord<>();
        assertThrows(NullPointerException.class, () -> r.add(null));
        assertTrue(r.entries().isEmpty());
    }
    @Test void duplicatesAllowed() {
        MedicalRecord<Integer> r = new MedicalRecord<>();
        r.add(1); r.add(1);
        assertEquals(2, r.entries().size());
    }
}
