// Problem43Wildcards.java (Java 17)
import java.util.*;
class OrderBase {
}
class OnlineOrder extends OrderBase {
}
class OrderWriter {
    static void add(List<? super OnlineOrder> xs,OnlineOrder x) {
        xs.add(Objects.requireNonNull(x));
    }
}