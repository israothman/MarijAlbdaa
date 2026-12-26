// Problem19Generic.java (Java 17)
import java.util.*;
class TransactionProcessor<T extends Number> {
    double sum(Collection<T> xs) {
        return xs.stream().mapToDouble(Number::doubleValue).sum();
    }
    double average(Collection<T> xs) {
        if(xs.isEmpty())throw new IllegalArgumentException();
        return sum(xs)/xs.size();
    }
}