// Problem40Wildcards.java (Java 17)
import java.util.*;
import java.util.function.*;
class ProductFilter {
    static <T> List<T> filter(List<? extends T> src,Predicate<? super T> p) {
        List<T> out=new ArrayList<>();
        for(T x:src)if(p.test(x))out.add(x);
        return List.copyOf(out);
    }
}