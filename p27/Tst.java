import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem27Test {
    @Test void bestIsLowestPrice() {
        Offer o = OfferTools.best(List.of(new Offer(30), new Offer(10), new Offer(20)));
        assertEquals(10, o.price);
    }
    @Test void zeroPriceAllowedAndBest() {
        assertEquals(0, OfferTools.best(List.of(new Offer(5), new Offer(0))).price);
    }
    @Test void negativePriceRejected() {
        assertThrows(IllegalArgumentException.class, () -> new Offer(-1));
    }
    @Test void emptyCollectionThrows() {
        assertThrows(NoSuchElementException.class, () -> OfferTools.best(new ArrayList<Offer>()));
    }
    @Test void worksForIntegersAndTies() {
        assertEquals(Integer.valueOf(1), OfferTools.best(Set.of(4, 1, 9)));
        Offer a = new Offer(2), b = new Offer(2);
        assertSame(a, OfferTools.best(List.of(a, b)));
    }
}
