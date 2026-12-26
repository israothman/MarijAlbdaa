// Problem26Generic.java (Java 17)
import java.util.*;
interface Product {
    String sku();
    int stock();
}
class Inventory<T extends Product> {
    private final Map<String,T> m=new HashMap<>();
    void add(T p) {
        m.put(p.sku(),p);
    }
    Optional<T> find(String s) {
        return Optional.ofNullable(m.get(s));
    }
    int totalStock() {
        return m.values().stream().mapToInt(Product::stock).sum();
    }
}