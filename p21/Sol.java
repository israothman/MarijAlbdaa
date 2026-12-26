// Problem21Generic.java (Java 17)
import java.util.*;
interface Identified {
    String id();
}
class FileRepository<T extends Identified> {
    private final Map<String,T> m=new HashMap<>();
    void save(T x) {
        m.put(x.id(),x);
    }
    Optional<T> find(String id) {
        return Optional.ofNullable(m.get(id));
    }
    boolean delete(String id) {
        return m.remove(id)!=null;
    }
}