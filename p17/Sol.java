// Problem17Generic.java (Java 17)
import java.util.*;
class MedicalRecord<T> {
    private final List<T> entries=new ArrayList<>();
    void add(T x) {
        entries.add(Objects.requireNonNull(x));
    }
    List<T> entries() {
        return List.copyOf(entries);
    }
    Optional<T> latest() {
        return entries.isEmpty()?Optional.empty():Optional.of(entries.get(entries.size()-1));
    }
}