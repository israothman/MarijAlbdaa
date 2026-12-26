import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class Problem9Test {
    @Test void canCarryBoundaries() {
        DeliveryVehicle v = new Van("v", 100);
        assertTrue(v.canCarry(100));
        assertTrue(v.canCarry(0.1));
        assertFalse(v.canCarry(100.01));
        assertFalse(v.canCarry(0));
        assertFalse(v.canCarry(-5));
    }
    @Test void findsFirstSuitable() {
        FleetManager f = new FleetManager();
        DeliveryVehicle bike = new Motorbike("m", 20);
        DeliveryVehicle van = new Van("v", 500);
        DeliveryVehicle truck = new Truck("t", 5000);
        f.add(bike); f.add(van); f.add(truck);
        assertSame(bike, f.findVehicle(10).get());
        assertSame(van, f.findVehicle(20.5).get());
        assertSame(truck, f.findVehicle(501).get());
    }
    @Test void noVehicleFits() {
        FleetManager f = new FleetManager();
        assertFalse(f.findVehicle(1).isPresent());
        f.add(new Van("v", 10));
        assertFalse(f.findVehicle(11).isPresent());
        assertFalse(f.findVehicle(0).isPresent());
    }
    @Test void invalidVehicles() {
        assertThrows(IllegalArgumentException.class, () -> new Truck("t", 0));
        assertThrows(IllegalArgumentException.class, () -> new Van("v", -1));
        assertThrows(IllegalArgumentException.class, () -> new Motorbike(null, 5));
        assertThrows(IllegalArgumentException.class, () -> new Truck(" ", 5));
    }
    @Test void nullAdd() {
        assertThrows(NullPointerException.class, () -> new FleetManager().add(null));
    }
}
