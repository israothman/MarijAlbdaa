import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
class Problem12Test {
    static BigDecimal d(String s) { return new BigDecimal(s); }
    @Test void subtotal() {
        assertEquals(0, d("23.97").compareTo(new OrderItem("Pizza", d("7.99"), 3).subtotal()));
    }
    @Test void orderTotal() {
        RestaurantOrder o = new RestaurantOrder();
        o.add(new OrderItem("Pizza", d("7.99"), 3));
        o.add(new OrderItem("Cola", d("1.50"), 2));
        assertEquals(0, d("26.97").compareTo(o.total()));
    }
    @Test void emptyOrder() {
        assertEquals(0, new RestaurantOrder().total().signum());
    }
    @Test void freeItemAllowedAndStateGrows() {
        RestaurantOrder o = new RestaurantOrder();
        o.add(new OrderItem("Water", BigDecimal.ZERO, 1));
        assertEquals(0, o.total().signum());
        o.add(new OrderItem("Tea", d("2"), 1));
        assertEquals(0, d("2").compareTo(o.total()));
    }
    @Test void invalidInput() {
        assertThrows(IllegalArgumentException.class, () -> new OrderItem("a", d("1"), 0));
        assertThrows(IllegalArgumentException.class, () -> new OrderItem("a", d("-1"), 1));
        assertThrows(IllegalArgumentException.class, () -> new OrderItem("", d("1"), 1));
        assertThrows(IllegalArgumentException.class, () -> new OrderItem("a", null, 1));
        assertThrows(NullPointerException.class, () -> new RestaurantOrder().add(null));
    }
}
