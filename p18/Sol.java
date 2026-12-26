// Problem18Generic.java (Java 17)
import java.util.*;
class GradeManager<T extends Number> {
    private final List<T> a=new ArrayList<>();
    void add(T n) {
        if(n==null||!Double.isFinite(n.doubleValue())||n.doubleValue()<0||n.doubleValue()>100)throw new IllegalArgumentException();
        a.add(n);
    }
    double average() {
        return a.stream().mapToDouble(Number::doubleValue).average().orElse(0);
    }
}