import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class Problem20Test {
    @Test void accessors() {
        Order<String> o = new Order<>("o1", "widget", 3);
        assertEquals("widget", o.item());
        assertEquals(3, o.quantity());
    }
    @Test void itemIdentityPreserved() {
        Object item = new Object();
        assertSame(item, new Order<>("o", item, 1).item());
    }
    @Test void minimumQuantityBoundary() {
        assertEquals(1, new Order<>("o", 5, 1).quantity());
        assertThrows(IllegalArgumentException.class, () -> new Order<>("o", 5, 0));
        assertThrows(IllegalArgumentException.class, () -> new Order<>("o", 5, -1));
    }
    @Test void invalidId() {
        assertThrows(IllegalArgumentException.class, () -> new Order<>(null, "x", 1));
        assertThrows(IllegalArgumentException.class, () -> new Order<>("", "x", 1));
        assertThrows(IllegalArgumentException.class, () -> new Order<>("   ", "x", 1));
    }
    @Test void nullItem() {
        assertThrows(IllegalArgumentException.class, () -> new Order<String>("o", null, 1));
    }
}
