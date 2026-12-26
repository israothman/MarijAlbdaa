// Problem7Reference.java (Java 17)
import java.math.*;
import java.util.*;
record CartLine(String id,BigDecimal price,int quantity) {
    CartLine {
        if(id==null||id.isBlank()||price==null||price.signum()<0||quantity<=0)throw new IllegalArgumentException();
    }
    BigDecimal total() {
        return price.multiply(BigDecimal.valueOf(quantity));
    }
}
class ShoppingCart  {
    private final Map<String,CartLine> lines=new LinkedHashMap<>();
    void add(CartLine l) {
        lines.put(l.id(),l);
    }
    BigDecimal total() {
        return lines.values().stream().map(CartLine::total).reduce(BigDecimal.ZERO,BigDecimal::add);
    }
}