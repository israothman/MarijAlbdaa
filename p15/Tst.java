import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
class Problem15Test {
    @Test void lightStartsOffAndToggles() {
        IoTDevice l = new SmartLight("l1");
        assertFalse(l.isOn());
        l.turnOn();
        assertTrue(l.isOn());
        l.turnOn();
        assertTrue(l.isOn());
        l.turnOff();
        assertFalse(l.isOn());
    }
    @Test void managerFindReturnsSameInstanceWithState() {
        DeviceManager m = new DeviceManager();
        IoTDevice l = new SmartLight("l1");
        m.add(l);
        m.find("l1").get().turnOn();
        assertTrue(l.isOn());
        assertEquals("l1", m.find("l1").get().id());
    }
    @Test void unknownDevice() {
        assertFalse(new DeviceManager().find("x").isPresent());
    }
    @Test void duplicateIdRejected() {
        DeviceManager m = new DeviceManager();
        IoTDevice a = new SmartLight("l1");
        m.add(a);
        assertThrows(IllegalArgumentException.class, () -> m.add(new SmartLight("l1")));
        assertSame(a, m.find("l1").get());
    }
    @Test void invalidInput() {
        assertThrows(IllegalArgumentException.class, () -> new SmartLight(null));
        assertThrows(IllegalArgumentException.class, () -> new SmartLight("  "));
        assertThrows(NullPointerException.class, () -> new DeviceManager().add(null));
    }
}
