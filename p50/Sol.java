// Problem50Collections.java (Java 17)
import java.math.*;
import java.util.*;
enum OrderStatus {
    RECEIVED,PREPARING,READY,DELIVERED,CANCELLED
}
record OrderItem(String name,int quantity,BigDecimal price) {
    OrderItem {
        if(name==null||name.isBlank()||quantity<=0||price==null||price.signum()<0)throw new IllegalArgumentException();
    }
    BigDecimal subtotal() {
        return price.multiply(BigDecimal.valueOf(quantity));
    }
}
class RestaurantOrder {
    private final String id;
    private final List<OrderItem> items;
    private OrderStatus status=OrderStatus.RECEIVED;
    RestaurantOrder(String id,List<OrderItem> xs) {
        if(id==null||id.isBlank()||xs==null||xs.isEmpty())throw new IllegalArgumentException();
        this.id=id;
        items=List.copyOf(xs);
    }
    String id() {
        return id;
    }
    OrderStatus status() {
        return status;
    }
    BigDecimal total() {
        return items.stream().map(OrderItem::subtotal).reduce(BigDecimal.ZERO,BigDecimal::add);
    }
    void move(OrderStatus n) {
        boolean ok=switch(status) {
            case RECEIVED->n==OrderStatus.PREPARING||n==OrderStatus.CANCELLED;
            case PREPARING->n==OrderStatus.READY||n==OrderStatus.CANCELLED;
            case READY->n==OrderStatus.DELIVERED;
            case DELIVERED,CANCELLED->false;
        };
        if(!ok)throw new IllegalStateException();
        status=n;
    }
}
class OrderManager {
    private final Map<String,RestaurantOrder> m=new LinkedHashMap<>();
    void add(RestaurantOrder o) {
        if(m.putIfAbsent(o.id(),o)!=null)throw new IllegalArgumentException();
    }
}