import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;

class Problem42Test {
    record M(String body) implements Message {}
    @Test void extractsBodiesInOrder() {
        assertIterableEquals(List.of("a", "b", "c"), new MessageProcessor<Message>().process(List.of(new M("a"), new M("b"), new M("c"))));
    }
    @Test void emptyListGivesEmpty() {
        assertTrue(new MessageProcessor<M>().process(new ArrayList<M>()).isEmpty());
    }
    @Test void subtypeListAccepted() {
        List<M> xs = List.of(new M("x"));
        assertEquals(List.of("x"), new MessageProcessor<Message>().process(xs));
    }
    @Test void nullListThrowsNpe() {
        assertThrows(NullPointerException.class, () -> new MessageProcessor<Message>().process(null));
    }
    @Test void resultIsUnmodifiable() {
        List<String> r = new MessageProcessor<Message>().process(List.of(new M("a")));
        assertThrows(UnsupportedOperationException.class, () -> r.add("z"));
    }
    @Test void nullElementThrowsNpe() {
        assertThrows(NullPointerException.class, () -> new MessageProcessor<Message>().process(Arrays.asList(new M("a"), null)));
    }
}
