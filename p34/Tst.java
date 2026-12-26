import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem34Test {
    @Test void copiesBooksIntoProductList() {
        List<Product> dest = new ArrayList<>();
        BookProduct b = new BookProduct("b1");
        ProductWriter.add(dest, List.of(b));
        assertSame(b, dest.get(0));
    }
    @Test void appendsAfterExisting() {
        List<Object> dest = new ArrayList<>(List.of("x"));
        ProductWriter.add(dest, List.of(new Product("p")));
        assertEquals(2, dest.size());
        assertEquals("x", dest.get(0));
    }
    @Test void emptySourceNoChange() {
        List<Product> dest = new ArrayList<>();
        ProductWriter.add(dest, new ArrayList<BookProduct>());
        assertEquals(0, dest.size());
    }
    @Test void nullSourceThrows() {
        assertThrows(NullPointerException.class, () -> ProductWriter.add(new ArrayList<Product>(), null));
    }
    @Test void nullDestThrows() {
        assertThrows(NullPointerException.class, () -> ProductWriter.add(null, List.of(new Product("p"))));
    }
}
