// Problem24Generic.java (Java 17)
import java.util.*;
class PriceCalculator<T extends Number> {
    double total(List<T> xs) {
        return xs.stream().mapToDouble(Number::doubleValue).sum();
    }
}