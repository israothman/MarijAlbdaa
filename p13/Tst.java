import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
class Problem13Test {
    static BigDecimal d(String s) { return new BigDecimal(s); }
    @Test void domesticCost() {
        assertEquals(0, d("25").compareTo(new DomesticShipment(d("10"), d("2.5")).cost()));
    }
    @Test void internationalAddsCustoms() {
        assertEquals(0, d("40").compareTo(new InternationalShipment(d("10"), d("2.5"), d("15")).cost()));
        assertEquals(0, d("25").compareTo(new InternationalShipment(d("10"), d("2.5"), BigDecimal.ZERO).cost()));
    }
    @Test void zeroRateAllowed() {
        assertEquals(0, d("7").compareTo(new InternationalShipment(d("1"), BigDecimal.ZERO, d("7")).cost()));
    }
    @Test void invalidWeight() {
        assertThrows(IllegalArgumentException.class, () -> new DomesticShipment(BigDecimal.ZERO, d("1")));
        assertThrows(IllegalArgumentException.class, () -> new DomesticShipment(d("-1"), d("1")));
        assertThrows(IllegalArgumentException.class, () -> new DomesticShipment(null, d("1")));
    }
    @Test void invalidRateOrFee() {
        assertThrows(IllegalArgumentException.class, () -> new DomesticShipment(d("1"), d("-1")));
        assertThrows(IllegalArgumentException.class, () -> new DomesticShipment(d("1"), null));
        assertThrows(IllegalArgumentException.class, () -> new InternationalShipment(d("1"), d("1"), d("-1")));
        assertThrows(IllegalArgumentException.class, () -> new InternationalShipment(d("1"), d("1"), null));
    }
}
