// Problem15Reference.java (Java 17)
import java.util.*;
interface IoTDevice  {
    String id();
    void turnOn();
    void turnOff();
    boolean isOn();
}
class SmartLight implements IoTDevice  {
    private final String id;
    private boolean on;
    SmartLight(String id) {
        if(id==null||id.isBlank())throw new IllegalArgumentException();
        this.id=id;
    }
    public String id() {
        return id;
    }
    public void turnOn() {
        on=true;
    }
    public void turnOff() {
        on=false;
    }
    public boolean isOn() {
        return on;
    }
}
class DeviceManager  {
    private final Map<String,IoTDevice> devices=new HashMap<>();
    void add(IoTDevice d) {
        if(devices.putIfAbsent(d.id(),d)!=null)throw new IllegalArgumentException();
    }
    Optional<IoTDevice> find(String id) {
        return Optional.ofNullable(devices.get(id));
    }
}