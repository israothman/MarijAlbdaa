// Problem12Reference.java (Java 17)
import java.math.*;
import java.util.*;
record OrderItem(String name,BigDecimal price,int qty) {
    OrderItem {
        if(name==null||name.isBlank()||price==null||price.signum()<0||qty<=0)throw new IllegalArgumentException();
    }
    BigDecimal subtotal() {
        return price.multiply(BigDecimal.valueOf(qty));
    }
}
class RestaurantOrder  {
    private final List<OrderItem> items=new ArrayList<>();
    void add(OrderItem i) {
        items.add(Objects.requireNonNull(i));
    }
    BigDecimal total() {
        return items.stream().map(OrderItem::subtotal).reduce(BigDecimal.ZERO,BigDecimal::add);
    }
}