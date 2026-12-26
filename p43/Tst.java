import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;

class Problem43Test {
    @Test void addsToSuperList() {
        List<OrderBase> l = new ArrayList<>(); OnlineOrder o = new OnlineOrder();
        OrderWriter.add(l, o);
        assertEquals(1, l.size());
        assertSame(o, l.get(0));
    }
    @Test void nullOrderThrowsAndNothingAdded() {
        List<Object> l = new ArrayList<>();
        assertThrows(NullPointerException.class, () -> OrderWriter.add(l, null));
        assertTrue(l.isEmpty());
    }
    @Test void keepsOrderOfInsertion() {
        List<Object> l = new ArrayList<>(); OnlineOrder a = new OnlineOrder(), b = new OnlineOrder();
        OrderWriter.add(l, a); OrderWriter.add(l, b);
        assertIterableEquals(List.of(a, b), l);
    }
    @Test void nullListThrowsNpe() {
        assertThrows(NullPointerException.class, () -> OrderWriter.add(null, new OnlineOrder()));
    }
    @Test void sameOrderCanBeAddedTwice() {
        List<OnlineOrder> l = new ArrayList<>(); OnlineOrder a = new OnlineOrder();
        OrderWriter.add(l, a); OrderWriter.add(l, a);
        assertEquals(2, l.size());
    }
}
