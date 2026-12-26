// Problem22Generic.java (Java 17)
import java.util.*;
interface Device {
    String id();
    void start();
}
class DeviceManager<T extends Device> {
    private final Map<String,T> m=new HashMap<>();
    void add(T d) {
        m.put(d.id(),d);
    }
    Optional<T> find(String id) {
        return Optional.ofNullable(m.get(id));
    }
    void startAll() {
        m.values().forEach(Device::start);
    }
}