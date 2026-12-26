// Problem13Reference.java (Java 17)
import java.math.*;
abstract class Shipment  {
    final BigDecimal weight,rate,fee;
    Shipment(BigDecimal w,BigDecimal r,BigDecimal f) {
        if(w==null||r==null||f==null||w.signum()<=0||r.signum()<0||f.signum()<0)throw new IllegalArgumentException();
        weight=w;
        rate=r;
        fee=f;
    }
    BigDecimal cost() {
        return weight.multiply(rate).add(fee);
    }
}
class DomesticShipment extends Shipment  {
    DomesticShipment(BigDecimal w,BigDecimal r) {
        super(w,r,BigDecimal.ZERO);
    }
}
class InternationalShipment extends Shipment  {
    InternationalShipment(BigDecimal w,BigDecimal r,BigDecimal customs) {
        super(w,r,customs);
    }
}