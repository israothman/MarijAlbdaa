// Problem11Reference.java (Java 17)
import java.math.*;
abstract class HealthPolicy  {
    abstract BigDecimal coverage(BigDecimal claim);
    protected BigDecimal validate(BigDecimal x) {
        if(x==null||x.signum()<0)throw new IllegalArgumentException();
        return x;
    }
}
class IndividualPolicy extends HealthPolicy  {
    private final BigDecimal rate;
    IndividualPolicy(BigDecimal r) {
        if(r.signum()<0||r.compareTo(BigDecimal.ONE)>0)throw new IllegalArgumentException();
        rate=r;
    }
    BigDecimal coverage(BigDecimal c) {
        return validate(c).multiply(rate);
    }
}
class Claim  {
    final BigDecimal amount;
    Claim(BigDecimal a) {
        if(a==null||a.signum()<0)throw new IllegalArgumentException();
        amount=a;
    }
}