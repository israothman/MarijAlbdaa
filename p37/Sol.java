// Problem37Wildcards.java (Java 17)
import java.util.*;
class Copier {
    static <T> void copy(List<? extends T> src,List<? super T> dst) {
        for(T x:src)dst.add(x);
    }
}