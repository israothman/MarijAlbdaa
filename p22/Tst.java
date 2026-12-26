import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.*;
import java.math.*;
import java.util.function.*;
class Problem22Test {
    static class Dev implements Device {
        final String id; int starts;
        Dev(String id) { this.id = id; }
        public String id() { return id; }
        public void start() { starts++; }
    }
    @Test void startAllStartsEachOnce() {
        DeviceManager<Dev> m = new DeviceManager<>();
        Dev a = new Dev("a"), b = new Dev("b");
        m.add(a); m.add(b);
        m.startAll();
        assertEquals(1, a.starts);
        assertEquals(1, b.starts);
        m.startAll();
        assertEquals(2, a.starts);
    }
    @Test void startAllOnEmptyIsNoop() {
        new DeviceManager<Dev>().startAll();
        assertFalse(new DeviceManager<Dev>().find("x").isPresent());
    }
    @Test void findReturnsAdded() {
        DeviceManager<Dev> m = new DeviceManager<>();
        Dev a = new Dev("a");
        m.add(a);
        assertSame(a, m.find("a").get());
        assertFalse(m.find("b").isPresent());
    }
    @Test void sameIdReplacesDevice() {
        DeviceManager<Dev> m = new DeviceManager<>();
        Dev a = new Dev("a"), a2 = new Dev("a");
        m.add(a); m.add(a2);
        m.startAll();
        assertEquals(0, a.starts);
        assertEquals(1, a2.starts);
    }
    @Test void addNullThrows() {
        assertThrows(NullPointerException.class, () -> new DeviceManager<Dev>().add(null));
    }
}
