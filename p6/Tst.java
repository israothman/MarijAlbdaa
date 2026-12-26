import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
class Problem6Test {
    static LocalDate d(int day) { return LocalDate.of(2027, 3, day); }
    @Test void nonOverlappingBookingsAccepted() {
        Hotel h = new Hotel();
        h.book(new Booking("101", d(1), d(5)));
        h.book(new Booking("101", d(5), d(8)));
        h.book(new Booking("102", d(2), d(4)));
    }
    @Test void overlapRejected() {
        Hotel h = new Hotel();
        h.book(new Booking("101", d(1), d(5)));
        assertThrows(IllegalStateException.class, () -> h.book(new Booking("101", d(4), d(6))));
        assertThrows(IllegalStateException.class, () -> h.book(new Booking("101", d(2), d(3))));
        assertThrows(IllegalStateException.class, () -> h.book(new Booking("101", d(1), d(5))));
    }
    @Test void rejectedBookingNotStored() {
        Hotel h = new Hotel();
        h.book(new Booking("1", d(1), d(5)));
        assertThrows(IllegalStateException.class, () -> h.book(new Booking("1", d(4), d(9))));
        h.book(new Booking("1", d(5), d(9)));
    }
    @Test void overlapsLogic() {
        Booking a = new Booking("r", d(1), d(5));
        assertTrue(a.overlaps(new Booking("r", d(4), d(10))));
        assertFalse(a.overlaps(new Booking("r", d(5), d(10))));
        assertFalse(a.overlaps(new Booking("x", d(1), d(5))));
    }
    @Test void invalidBookings() {
        assertThrows(IllegalArgumentException.class, () -> new Booking("1", d(5), d(5)));
        assertThrows(IllegalArgumentException.class, () -> new Booking("1", d(6), d(5)));
        assertThrows(IllegalArgumentException.class, () -> new Booking(null, d(1), d(2)));
        assertThrows(IllegalArgumentException.class, () -> new Booking("1", null, d(2)));
        assertThrows(NullPointerException.class, () -> new Hotel().book(null));
    }
}
