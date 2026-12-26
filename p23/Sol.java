// Problem23Generic.java (Java 17)
import java.util.*;
class Result<T extends Comparable<T>> {
    private final List<T> a=new ArrayList<>();
    void add(T x) {
        a.add(Objects.requireNonNull(x));
    }
    List<T> sorted() {
        return a.stream().sorted().toList();
    }
}