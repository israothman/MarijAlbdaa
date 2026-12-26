import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;

class Problem46Test {
    static Product p(String id, String price) { return new Product(id, "N" + id, new BigDecimal(price)); }
    @Test void totalSumsPriceTimesQty() {
        ShoppingCart c = new ShoppingCart();
        c.add(p("1", "2.50"), 2); c.add(p("2", "10"), 1);
        assertEquals(0, new BigDecimal("15.00").compareTo(c.total()));
    }
    @Test void addingSameProductMergesQuantity() {
        ShoppingCart c = new ShoppingCart();
        c.add(p("1", "3"), 1); c.add(p("1", "3"), 4);
        assertEquals(0, new BigDecimal("15").compareTo(c.total()));
    }
    @Test void emptyCartTotalZeroAndRemoveMissingFalse() {
        ShoppingCart c = new ShoppingCart();
        assertEquals(0, BigDecimal.ZERO.compareTo(c.total()));
        assertFalse(c.remove("x"));
    }
    @Test void removeUpdatesTotal() {
        ShoppingCart c = new ShoppingCart();
        c.add(p("1", "3"), 2); c.add(p("2", "4"), 1);
        assertTrue(c.remove("1"));
        assertEquals(0, new BigDecimal("4").compareTo(c.total()));
        assertFalse(c.remove("1"));
    }
    @Test void invalidInputsThrow() {
        ShoppingCart c = new ShoppingCart();
        assertThrows(IllegalArgumentException.class, () -> c.add(p("1", "1"), 0));
        assertThrows(IllegalArgumentException.class, () -> c.add(p("1", "1"), -2));
        assertThrows(IllegalArgumentException.class, () -> new Product(" ", "n", BigDecimal.ONE));
        assertThrows(IllegalArgumentException.class, () -> new Product("1", "n", new BigDecimal("-1")));
        assertThrows(NullPointerException.class, () -> c.add(null, 1));
    }
    @Test void conflictingPriceRejectedAndStateKept() {
        ShoppingCart c = new ShoppingCart();
        c.add(p("1", "3"), 1);
        assertThrows(IllegalArgumentException.class, () -> c.add(p("1", "4"), 1));
        assertEquals(0, new BigDecimal("3").compareTo(c.total()));
    }
}
