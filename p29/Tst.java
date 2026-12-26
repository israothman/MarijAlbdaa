import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem29Test {
    @Test void okHoldsDataNoError() {
        ApiResponse<String> r = ApiResponse.ok("hi");
        assertEquals("hi", r.data().get());
        assertFalse(r.error().isPresent());
    }
    @Test void failHoldsErrorNoData() {
        ApiResponse<String> r = ApiResponse.fail("boom");
        assertEquals("boom", r.error().get());
        assertFalse(r.data().isPresent());
    }
    @Test void okNullThrows() {
        assertThrows(NullPointerException.class, () -> ApiResponse.ok(null));
    }
    @Test void failNullThrowsIae() {
        assertThrows(IllegalArgumentException.class, () -> ApiResponse.fail(null));
    }
    @Test void failBlankThrows() {
        assertThrows(IllegalArgumentException.class, () -> ApiResponse.fail(""));
        assertThrows(IllegalArgumentException.class, () -> ApiResponse.fail("   "));
    }
    @Test void okWithEmptyStringAllowed() {
        assertEquals("", ApiResponse.ok("").data().get());
    }
}
