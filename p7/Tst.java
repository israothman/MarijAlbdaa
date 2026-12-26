import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
class Problem7Test {
    static BigDecimal d(String s) { return new BigDecimal(s); }
    @Test void lineTotal() {
        assertEquals(0, d("7.50").compareTo(new CartLine("a", d("2.50"), 3).total()));
    }
    @Test void cartTotalSums() {
        ShoppingCart c = new ShoppingCart();
        c.add(new CartLine("a", d("2.50"), 3));
        c.add(new CartLine("b", d("10"), 1));
        assertEquals(0, d("17.50").compareTo(c.total()));
    }
    @Test void sameIdReplacesLine() {
        ShoppingCart c = new ShoppingCart();
        c.add(new CartLine("a", d("5"), 2));
        c.add(new CartLine("a", d("1"), 1));
        assertEquals(0, d("1").compareTo(c.total()));
    }
    @Test void emptyAndFreeItem() {
        ShoppingCart c = new ShoppingCart();
        assertEquals(0, c.total().signum());
        c.add(new CartLine("free", BigDecimal.ZERO, 5));
        assertEquals(0, c.total().signum());
    }
    @Test void invalidInput() {
        assertThrows(IllegalArgumentException.class, () -> new CartLine("a", d("1"), 0));
        assertThrows(IllegalArgumentException.class, () -> new CartLine("a", d("-1"), 1));
        assertThrows(IllegalArgumentException.class, () -> new CartLine(" ", d("1"), 1));
        assertThrows(IllegalArgumentException.class, () -> new CartLine("a", null, 1));
        assertThrows(NullPointerException.class, () -> new ShoppingCart().add(null));
    }
}
