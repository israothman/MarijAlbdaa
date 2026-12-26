// Problem25Generic.java (Java 17)
import java.util.*;
import java.util.function.*;
class EventBus<T> {
    private final List<Consumer<T>> listeners=new ArrayList<>();
    void subscribe(Consumer<T> c) {
        listeners.add(Objects.requireNonNull(c));
    }
    void publish(T e) {
        listeners.forEach(c->c.accept(e));
    }
}