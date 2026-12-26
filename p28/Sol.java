// Problem28Generic.java (Java 17)
import java.util.*;
class Cache<K,V> {
    private final Map<K,V> m=new HashMap<>();
    void put(K k,V v) {
        m.put(Objects.requireNonNull(k),Objects.requireNonNull(v));
    }
    Optional<V> get(K k) {
        return Optional.ofNullable(m.get(k));
    }
    boolean evict(K k) {
        return m.remove(k)!=null;
    }
}