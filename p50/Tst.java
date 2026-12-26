import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;

class Problem50Test {
    static RestaurantOrder o() { return new RestaurantOrder("o1", List.of(new OrderItem("pizza", 2, new BigDecimal("8.50")), new OrderItem("cola", 1, new BigDecimal("2")))); }
    @Test void totalComputed() {
        assertEquals(0, new BigDecimal("19.00").compareTo(o().total()));
        RestaurantOrder r = o();
        assertEquals(OrderStatus.RECEIVED, r.status());
        r.move(OrderStatus.PREPARING); r.move(OrderStatus.READY); r.move(OrderStatus.DELIVERED);
        assertEquals(OrderStatus.DELIVERED, r.status());
    }
    @Test void illegalTransitionThrowsAndKeepsState() {
        RestaurantOrder r = o();
        assertThrows(IllegalStateException.class, () -> r.move(OrderStatus.READY));
        assertThrows(IllegalStateException.class, () -> r.move(OrderStatus.RECEIVED));
        assertEquals(OrderStatus.RECEIVED, r.status());
    }
    @Test void terminalStatesAreFinal() {
        RestaurantOrder r = o(); r.move(OrderStatus.CANCELLED);
        assertThrows(IllegalStateException.class, () -> r.move(OrderStatus.PREPARING));
        RestaurantOrder d = o(); d.move(OrderStatus.PREPARING); d.move(OrderStatus.READY);
        assertThrows(IllegalStateException.class, () -> d.move(OrderStatus.CANCELLED));
    }
    @Test void invalidConstructionThrows() {
        assertThrows(IllegalArgumentException.class, () -> new RestaurantOrder("", List.of(new OrderItem("a", 1, BigDecimal.ONE))));
        assertThrows(IllegalArgumentException.class, () -> new RestaurantOrder("x", List.of()));
        assertThrows(IllegalArgumentException.class, () -> new RestaurantOrder("x", null));
        assertThrows(IllegalArgumentException.class, () -> new OrderItem("a", 0, BigDecimal.ONE));
    }
    @Test void managerRejectsDuplicateIds() {
        OrderManager m = new OrderManager();
        m.add(o());
        assertThrows(IllegalArgumentException.class, () -> m.add(o()));
    }
    @Test void itemsDefensivelyCopied() {
        List<OrderItem> xs = new ArrayList<>(List.of(new OrderItem("a", 1, BigDecimal.TEN)));
        RestaurantOrder r = new RestaurantOrder("i", xs);
        xs.add(new OrderItem("b", 1, BigDecimal.TEN));
        assertEquals(0, BigDecimal.TEN.compareTo(r.total()));
    }
}
