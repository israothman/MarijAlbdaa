import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem26Test {
    record Item(String sku, int stock) implements Product { }
    @Test void totalStockSums() {
        Inventory<Item> i = new Inventory<>();
        i.add(new Item("a", 3)); i.add(new Item("b", 4));
        assertEquals(7, i.totalStock());
    }
    @Test void emptyTotalIsZero() {
        assertEquals(0, new Inventory<Item>().totalStock());
    }
    @Test void sameSkuReplaces() {
        Inventory<Item> i = new Inventory<>();
        i.add(new Item("a", 3)); i.add(new Item("a", 10));
        assertEquals(10, i.totalStock());
        assertEquals(10, i.find("a").get().stock());
    }
    @Test void findMissing() {
        Inventory<Item> i = new Inventory<>();
        assertFalse(i.find("q").isPresent());
        i.add(new Item("q", 0));
        assertTrue(i.find("q").isPresent());
    }
    @Test void addNullThrows() {
        assertThrows(NullPointerException.class, () -> new Inventory<Item>().add(null));
    }
}
