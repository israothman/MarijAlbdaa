import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem33Test {
    @Test void namesInOrder() {
        assertIterableEquals(List.of("a", "b"), StudentReader.names(List.of(new Student("a"), new Student("b"))));
    }
    @Test void acceptsSubtypeList() {
        List<HonorsStudent> hs = List.of(new HonorsStudent("h"));
        assertIterableEquals(List.of("h"), StudentReader.names(hs));
    }
    @Test void emptyListGivesEmpty() {
        assertTrue(StudentReader.names(List.of()).isEmpty());
    }
    @Test void nullListThrows() {
        assertThrows(NullPointerException.class, () -> StudentReader.names(null));
    }
    @Test void nullElementThrows() {
        assertThrows(NullPointerException.class, () -> StudentReader.names(Arrays.asList(new Student("a"), null)));
    }
    @Test void nullNameYieldsNpcBecauseToListAllowsNull() {
        List<String> r = StudentReader.names(List.of(new Student(null)));
        assertEquals(1, r.size());
        assertNull(r.get(0));
    }
}
