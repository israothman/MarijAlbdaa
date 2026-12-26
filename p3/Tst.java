import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.List;
class Problem3Test {
    @Test void types() {
        assertEquals("Car", new Car("A1").type());
        assertEquals("Bus", new Bus("B1").type());
        assertEquals("ElectricCar:350", new ElectricCar("E1", 350).type());
    }
    @Test void managerKeepsOrder() {
        TransportationManager m = new TransportationManager();
        m.add(new Bus("b")); m.add(new ElectricCar("e", 1)); m.add(new Car("c"));
        assertEquals(List.of("Bus", "ElectricCar:1", "Car"), m.types());
    }
    @Test void emptyManager() {
        assertTrue(new TransportationManager().types().isEmpty());
    }
    @Test void invalidVehicles() {
        assertThrows(IllegalArgumentException.class, () -> new Car(null));
        assertThrows(IllegalArgumentException.class, () -> new Bus(" "));
        assertThrows(IllegalArgumentException.class, () -> new ElectricCar("e", 0));
        assertThrows(IllegalArgumentException.class, () -> new ElectricCar("e", -5));
    }
    @Test void nullAddAndSnapshot() {
        TransportationManager m = new TransportationManager();
        assertThrows(NullPointerException.class, () -> m.add(null));
        List<String> before = m.types();
        m.add(new Car("c"));
        assertEquals(0, before.size());
        assertEquals(1, m.types().size());
    }
}
