// Problem35Wildcards.java (Java 17)
import java.util.*;
class Ranking {
    static <T extends Comparable<? super T>> T max(Collection<? extends T> xs) {
        return xs.stream().max(Comparator.naturalOrder()).orElseThrow();
    }
}