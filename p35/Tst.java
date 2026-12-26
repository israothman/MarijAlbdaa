import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem35Test {
    @Test void maxOfIntegers() {
        assertEquals(Integer.valueOf(9), Ranking.max(List.of(3, 9, 1)));
    }
    @Test void maxOfStrings() {
        assertEquals("pear", Ranking.max(Set.of("apple", "pear", "fig")));
    }
    @Test void singleElement() {
        assertEquals(Integer.valueOf(5), Ranking.max(List.of(5)));
    }
    @Test void emptyThrows() {
        assertThrows(NoSuchElementException.class, () -> Ranking.max(new ArrayList<Integer>()));
    }
    @Test void nullCollectionThrows() {
        assertThrows(NullPointerException.class, () -> Ranking.max((Collection<Integer>) null));
    }
    @Test void negativeNumbers() {
        assertEquals(Integer.valueOf(-1), Ranking.max(List.of(-5, -1, -3)));
    }
}
