// Problem42Wildcards.java (Java 17)
import java.util.*;
interface Message {
    String body();
}
class MessageProcessor<T extends Message> {
    List<String> process(List<? extends T> xs) {
        return xs.stream().map(Message::body).toList();
    }
}