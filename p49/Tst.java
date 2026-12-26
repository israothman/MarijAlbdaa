import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;

class Problem49Test {
    @Test void emergencyBeforeUrgentBeforeNormal() {
        PatientQueue q = new PatientQueue();
        q.register("1", "n", Priority.NORMAL); q.register("2", "u", Priority.URGENT); q.register("3", "e", Priority.EMERGENCY);
        assertEquals("3", q.next().get().id());
        assertEquals("2", q.next().get().id());
        assertEquals("1", q.next().get().id());
    }
    @Test void fifoWithinSamePriority() {
        PatientQueue q = new PatientQueue();
        q.register("a", "x", Priority.URGENT); q.register("b", "y", Priority.URGENT);
        assertEquals("a", q.next().get().id());
        assertEquals("b", q.next().get().id());
    }
    @Test void emptyQueueGivesEmptyOptional() {
        PatientQueue q = new PatientQueue();
        assertTrue(q.next().isEmpty());
        q.register("a", "x", Priority.NORMAL); q.next();
        assertTrue(q.next().isEmpty());
    }
    @Test void duplicateIdRejectedButReusableAfterServed() {
        PatientQueue q = new PatientQueue();
        q.register("a", "x", Priority.NORMAL);
        assertThrows(IllegalArgumentException.class, () -> q.register("a", "y", Priority.URGENT));
        q.next();
        q.register("a", "z", Priority.NORMAL);
        assertEquals("z", q.next().get().name());
    }
    @Test void invalidArgsThrow() {
        PatientQueue q = new PatientQueue();
        assertThrows(IllegalArgumentException.class, () -> q.register(null, "n", Priority.NORMAL));
        assertThrows(IllegalArgumentException.class, () -> q.register("1", " ", Priority.NORMAL));
        assertThrows(IllegalArgumentException.class, () -> q.register("1", "n", null));
        assertTrue(q.next().isEmpty());
    }
}
