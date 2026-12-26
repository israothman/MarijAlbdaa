// Problem9Reference.java (Java 17)
import java.util.*;
abstract class DeliveryVehicle  {
    final String id;
    final double capacity;
    DeliveryVehicle(String id,double c) {
        if(id==null||id.isBlank()||c<=0)throw new IllegalArgumentException();
        this.id=id;
        capacity=c;
    }
    boolean canCarry(double weight) {
        return weight>0&&weight<=capacity;
    }
}
class Truck extends DeliveryVehicle  {
    Truck(String i,double c) {
        super(i,c);
    }
}
class Van extends DeliveryVehicle  {
    Van(String i,double c) {
        super(i,c);
    }
}
class Motorbike extends DeliveryVehicle  {
    Motorbike(String i,double c) {
        super(i,c);
    }
}
class FleetManager  {
    private final List<DeliveryVehicle> fleet=new ArrayList<>();
    void add(DeliveryVehicle v) {
        fleet.add(Objects.requireNonNull(v));
    }
    Optional<DeliveryVehicle> findVehicle(double w) {
        return fleet.stream().filter(v->v.canCarry(w)).findFirst();
    }
}