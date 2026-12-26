import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;

class Problem41Test {
    @Test void movesSubtypesIntoSupertypeList() {
        List<Manager> src = new ArrayList<>(List.of(new Manager(), new Manager()));
        List<Employee> dst = new ArrayList<>();
        Transfer.<Manager>move(src, dst);
        assertEquals(2, dst.size());
        assertSame(src.get(0), dst.get(0));
    }
    @Test void sourceUnchangedAfterMove() {
        List<Developer> src = new ArrayList<>(List.of(new Developer()));
        List<Object> dst = new ArrayList<>();
        Transfer.<Developer>move(src, dst);
        assertEquals(1, src.size());
        assertEquals(1, dst.size());
    }
    @Test void emptySourceLeavesDestination() {
        List<Employee> dst = new ArrayList<>(List.of(new Employee()));
        Transfer.<Employee>move(new ArrayList<Manager>(), dst);
        assertEquals(1, dst.size());
    }
    @Test void appendsAfterExistingElements() {
        Employee e = new Employee(); Manager m = new Manager();
        List<Employee> dst = new ArrayList<>(List.of(e));
        Transfer.<Manager>move(List.of(m), dst);
        assertIterableEquals(List.of(e, m), dst);
    }
    @Test void nullSourceThrowsNpe() {
        assertThrows(NullPointerException.class, () -> Transfer.<Employee>move(null, new ArrayList<Employee>()));
    }
    @Test void immutableDestinationThrows() {
        assertThrows(UnsupportedOperationException.class, () -> Transfer.<Manager>move(List.of(new Manager()), List.<Employee>of()));
    }
}
