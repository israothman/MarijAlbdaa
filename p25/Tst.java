import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem25Test {
    @Test void allListenersReceiveEventInOrder() {
        EventBus<String> b = new EventBus<>();
        List<String> log = new ArrayList<>();
        b.subscribe(e -> log.add("1:" + e));
        b.subscribe(e -> log.add("2:" + e));
        b.publish("x");
        assertIterableEquals(List.of("1:x", "2:x"), log);
    }
    @Test void publishWithoutSubscribersIsNoop() {
        EventBus<String> b = new EventBus<>();
        b.publish("x");
        List<String> log = new ArrayList<>();
        b.subscribe(log::add);
        assertTrue(log.isEmpty());
    }
    @Test void nullSubscriberThrows() {
        assertThrows(NullPointerException.class, () -> new EventBus<String>().subscribe(null));
    }
    @Test void nullEventDeliveredToListener() {
        EventBus<String> b = new EventBus<>();
        List<String> log = new ArrayList<>();
        b.subscribe(log::add);
        b.publish(null);
        assertEquals(1, log.size());
        assertNull(log.get(0));
    }
    @Test void listenerExceptionPropagatesAndStopsLaterListeners() {
        EventBus<Integer> b = new EventBus<>();
        int[] n = {0};
        b.subscribe(e -> { throw new IllegalStateException(); });
        b.subscribe(e -> n[0]++);
        assertThrows(IllegalStateException.class, () -> b.publish(1));
        assertEquals(0, n[0]);
    }
}
