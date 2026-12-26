// Problem30Generic.java (Java 17)
import java.util.*;
class GenericQueue<T> {
    private final Queue<T> q=new ArrayDeque<>();
    void enqueue(T x) {
        q.add(Objects.requireNonNull(x));
    }
    Optional<T> dequeue() {
        return Optional.ofNullable(q.poll());
    }
    int size() {
        return q.size();
    }
}