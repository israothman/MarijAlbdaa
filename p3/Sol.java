// Problem3Reference.java (Java 17)
import java.util.*;
abstract class Vehicle  {
    final String plate;
    Vehicle(String p) {
        if(p==null||p.isBlank())throw new IllegalArgumentException();
        plate=p;
    }
    abstract String type();
}
class Car extends Vehicle  {
    Car(String p) {
        super(p);
    }
    String type() {
        return "Car";
    }
}
class Bus extends Vehicle  {
    Bus(String p) {
        super(p);
    }
    String type() {
        return "Bus";
    }
}
class ElectricCar extends Vehicle  {
    private final int range;
    ElectricCar(String p,int r) {
        super(p);
        if(r<=0)throw new IllegalArgumentException();
        range=r;
    }
    String type() {
        return "ElectricCar:"+range;
    }
}
class TransportationManager  {
    private final List<Vehicle> vehicles=new ArrayList<>();
    void add(Vehicle v) {
        vehicles.add(Objects.requireNonNull(v));
    }
    List<String> types() {
        return vehicles.stream().map(Vehicle::type).toList();
    }
}