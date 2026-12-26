import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
class Problem11Test {
    static BigDecimal d(String s) { return new BigDecimal(s); }
    @Test void coverageComputed() {
        assertEquals(0, d("80").compareTo(new IndividualPolicy(d("0.8")).coverage(d("100"))));
        assertEquals(0, d("1000").compareTo(new IndividualPolicy(BigDecimal.ONE).coverage(d("1000"))));
    }
    @Test void zeroRateAndZeroClaim() {
        assertEquals(0, new IndividualPolicy(BigDecimal.ZERO).coverage(d("500")).signum());
        assertEquals(0, new IndividualPolicy(d("0.5")).coverage(BigDecimal.ZERO).signum());
    }
    @Test void invalidRate() {
        assertThrows(IllegalArgumentException.class, () -> new IndividualPolicy(d("1.01")));
        assertThrows(IllegalArgumentException.class, () -> new IndividualPolicy(d("-0.1")));
        assertThrows(NullPointerException.class, () -> new IndividualPolicy(null));
    }
    @Test void invalidClaimAmount() {
        IndividualPolicy p = new IndividualPolicy(d("0.5"));
        assertThrows(IllegalArgumentException.class, () -> p.coverage(null));
        assertThrows(IllegalArgumentException.class, () -> p.coverage(d("-1")));
    }
    @Test void claimValidation() {
        assertEquals(0, d("5").compareTo(new Claim(d("5")).amount));
        assertEquals(0, new Claim(BigDecimal.ZERO).amount.signum());
        assertThrows(IllegalArgumentException.class, () -> new Claim(d("-0.01")));
        assertThrows(IllegalArgumentException.class, () -> new Claim(null));
    }
}
