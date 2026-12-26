import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem32Test {
    @Test void addsToListOfSupertype() {
        List<EmployeeBase> target = new ArrayList<>();
        Manager m = new Manager();
        ManagerTools.add(target, List.of(m));
        assertEquals(1, target.size());
        assertSame(m, target.get(0));
    }
    @Test void addsToObjectList() {
        List<Object> t = new ArrayList<>(List.of("x"));
        ManagerTools.add(t, List.of(new Manager(), new Manager()));
        assertEquals(3, t.size());
    }
    @Test void emptySourceLeavesTargetUnchanged() {
        List<Manager> t = new ArrayList<>();
        ManagerTools.add(t, List.of());
        assertTrue(t.isEmpty());
    }
    @Test void nullSourceThrows() {
        assertThrows(NullPointerException.class, () -> ManagerTools.add(new ArrayList<Manager>(), null));
    }
    @Test void immutableTargetThrows() {
        assertThrows(UnsupportedOperationException.class, () -> ManagerTools.add(List.<Manager>of(), List.of(new Manager())));
    }
}
