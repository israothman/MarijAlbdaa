// Problem36Wildcards.java (Java 17)
import java.math.*;
import java.util.*;
interface PaymentMethod {
    String pay(BigDecimal a);
}
class PaymentBatch {
    static List<String> process(List<? extends PaymentMethod> xs,BigDecimal a) {
        if(a==null||a.signum()<=0)throw new IllegalArgumentException();
        return xs.stream().map(x->x.pay(a)).toList();
    }
}