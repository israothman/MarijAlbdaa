import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;

class Problem47Test {
    @Test void enrollAndCount() {
        EnrollmentService s = new EnrollmentService();
        assertTrue(s.enroll("math", "ann")); assertTrue(s.enroll("math", "bob"));
        assertEquals(2, s.count("math"));
    }
    @Test void duplicateEnrollReturnsFalse() {
        EnrollmentService s = new EnrollmentService();
        assertTrue(s.enroll("c", "s"));
        assertFalse(s.enroll("c", "s"));
        assertEquals(1, s.count("c"));
    }
    @Test void unknownCourseCountsZero() {
        assertEquals(0, new EnrollmentService().count("none"));
    }
    @Test void coursesAreIndependent() {
        EnrollmentService s = new EnrollmentService();
        s.enroll("a", "x"); assertTrue(s.enroll("b", "x"));
        assertEquals(1, s.count("a")); assertEquals(1, s.count("b"));
    }
    @Test void invalidArgsThrow() {
        EnrollmentService s = new EnrollmentService();
        assertThrows(IllegalArgumentException.class, () -> s.enroll(null, "s"));
        assertThrows(IllegalArgumentException.class, () -> s.enroll("c", " "));
        assertThrows(IllegalArgumentException.class, () -> s.count(""));
        assertThrows(IllegalArgumentException.class, () -> s.count(null));
    }
}
