import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem28Test {
    @Test void putGet() {
        Cache<String, Integer> c = new Cache<>();
        c.put("a", 1);
        assertEquals(Integer.valueOf(1), c.get("a").get());
        assertFalse(c.get("b").isPresent());
    }
    @Test void putOverwrites() {
        Cache<String, Integer> c = new Cache<>();
        c.put("a", 1); c.put("a", 2);
        assertEquals(Integer.valueOf(2), c.get("a").get());
    }
    @Test void evictReturnsTrueOnce() {
        Cache<String, Integer> c = new Cache<>();
        c.put("a", 1);
        assertTrue(c.evict("a"));
        assertFalse(c.evict("a"));
        assertFalse(c.get("a").isPresent());
    }
    @Test void nullKeyOrValueThrows() {
        Cache<String, Integer> c = new Cache<>();
        assertThrows(NullPointerException.class, () -> c.put(null, 1));
        assertThrows(NullPointerException.class, () -> c.put("a", null));
        assertFalse(c.get("a").isPresent());
    }
    @Test void getNullKeyIsEmpty() {
        assertFalse(new Cache<String, String>().get(null).isPresent());
    }
}
