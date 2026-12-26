import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class Problem18Test {
    @Test void averageOfIntegers() {
        GradeManager<Integer> g = new GradeManager<>();
        g.add(80); g.add(90); g.add(100);
        assertEquals(90.0, g.average(), 1e-9);
    }
    @Test void averageOfDoubles() {
        GradeManager<Double> g = new GradeManager<>();
        g.add(70.5); g.add(80.5);
        assertEquals(75.5, g.average(), 1e-9);
    }
    @Test void emptyAverageIsZero() {
        assertEquals(0.0, new GradeManager<Integer>().average(), 0.0);
    }
    @Test void boundariesAccepted() {
        GradeManager<Integer> g = new GradeManager<>();
        g.add(0); g.add(100);
        assertEquals(50.0, g.average(), 1e-9);
    }
    @Test void invalidGrades() {
        GradeManager<Double> g = new GradeManager<>();
        assertThrows(IllegalArgumentException.class, () -> g.add(-0.1));
        assertThrows(IllegalArgumentException.class, () -> g.add(100.1));
        assertThrows(IllegalArgumentException.class, () -> g.add(Double.NaN));
        assertThrows(IllegalArgumentException.class, () -> g.add(Double.POSITIVE_INFINITY));
        assertThrows(IllegalArgumentException.class, () -> g.add(null));
        assertEquals(0.0, g.average(), 0.0);
    }
}
