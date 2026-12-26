import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem30Test {
    @Test void fifoOrder() {
        GenericQueue<Integer> q = new GenericQueue<>();
        q.enqueue(1); q.enqueue(2); q.enqueue(3);
        assertEquals(3, q.size());
        assertEquals(Integer.valueOf(1), q.dequeue().get());
        assertEquals(Integer.valueOf(2), q.dequeue().get());
        assertEquals(1, q.size());
    }
    @Test void dequeueEmptyIsEmptyOptional() {
        GenericQueue<String> q = new GenericQueue<>();
        assertFalse(q.dequeue().isPresent());
        assertEquals(0, q.size());
    }
    @Test void drainToEmpty() {
        GenericQueue<String> q = new GenericQueue<>();
        q.enqueue("a");
        assertEquals("a", q.dequeue().get());
        assertFalse(q.dequeue().isPresent());
        assertEquals(0, q.size());
    }
    @Test void enqueueNullThrowsAndSizeUnchanged() {
        GenericQueue<String> q = new GenericQueue<>();
        assertThrows(NullPointerException.class, () -> q.enqueue(null));
        assertEquals(0, q.size());
    }
    @Test void duplicatesAllowed() {
        GenericQueue<String> q = new GenericQueue<>();
        q.enqueue("a"); q.enqueue("a");
        assertEquals(2, q.size());
    }
}
