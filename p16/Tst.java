import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class Problem16Test {
    @Test void putGetRemove() {
        Warehouse<Integer> w = new Warehouse<>();
        w.put("a", 5);
        assertEquals(Integer.valueOf(5), w.get("a").get());
        assertEquals(1, w.size());
        assertEquals(Integer.valueOf(5), w.remove("a"));
        assertEquals(0, w.size());
        assertFalse(w.get("a").isPresent());
    }
    @Test void overwriteKeepsSize() {
        Warehouse<String> w = new Warehouse<>();
        w.put("a", "x");
        w.put("a", "y");
        assertEquals(1, w.size());
        assertEquals("y", w.get("a").get());
    }
    @Test void removeMissingReturnsNull() {
        assertNull(new Warehouse<String>().remove("zz"));
    }
    @Test void invalidPut() {
        Warehouse<String> w = new Warehouse<>();
        assertThrows(IllegalArgumentException.class, () -> w.put(null, "x"));
        assertThrows(IllegalArgumentException.class, () -> w.put(" ", "x"));
        assertThrows(IllegalArgumentException.class, () -> w.put("a", null));
        assertEquals(0, w.size());
    }
    @Test void worksWithDifferentTypes() {
        Warehouse<java.util.List<String>> w = new Warehouse<>();
        w.put("l", java.util.List.of("p", "q"));
        assertEquals(java.util.List.of("p", "q"), w.get("l").get());
        assertFalse(w.get(null).isPresent());
    }
}
