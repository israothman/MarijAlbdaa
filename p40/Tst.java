import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem40Test {
    @Test void filtersMatching() {
        assertIterableEquals(List.of(2, 4), ProductFilter.filter(List.of(1, 2, 3, 4), x -> x % 2 == 0));
    }
    @Test void emptySourceGivesEmpty() {
        assertTrue(ProductFilter.filter(new ArrayList<String>(), x -> true).isEmpty());
    }
    @Test void nonePass() {
        assertTrue(ProductFilter.filter(List.of(1, 2), x -> false).isEmpty());
    }
    @Test void predicateOnSupertypeAccepted() {
        Predicate<Object> p = o -> o.toString().length() > 1;
        List<String> r = ProductFilter.filter(List.of("a", "bb"), p);
        assertIterableEquals(List.of("bb"), r);
    }
    @Test void resultImmutableAndIndependent() {
        List<Integer> src = new ArrayList<>(List.of(1));
        List<Integer> r = ProductFilter.filter(src, x -> true);
        src.add(2);
        assertEquals(1, r.size());
        assertThrows(UnsupportedOperationException.class, () -> r.add(3));
    }
    @Test void nullPredicateThrows() {
        assertThrows(NullPointerException.class, () -> ProductFilter.filter(List.of(1), null));
    }
    @Test void nullElementPassingFilterThrows() {
        assertThrows(NullPointerException.class, () -> ProductFilter.filter(Arrays.asList((Integer) null), x -> true));
    }
}
