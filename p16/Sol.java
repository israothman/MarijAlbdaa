// Problem16Generic.java (Java 17)
import java.util.*;
class Warehouse<T> {
    private final Map<String,T> data=new HashMap<>();
    void put(String id,T x) {
        if(id==null||id.isBlank()||x==null)throw new IllegalArgumentException();
        data.put(id,x);
    }
    Optional<T> get(String id) {
        return Optional.ofNullable(data.get(id));
    }
    T remove(String id) {
        return data.remove(id);
    }
    int size() {
        return data.size();
    }
}