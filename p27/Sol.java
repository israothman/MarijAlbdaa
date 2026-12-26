// Problem27Generic.java (Java 17)
import java.util.*;
class Offer implements Comparable<Offer> {
    final int price;
    Offer(int p) {
        if(p<0)throw new IllegalArgumentException();
        price=p;
    }
    public int compareTo(Offer o) {
        return Integer.compare(price,o.price);
    }
}
class OfferTools {
    static <T extends Comparable<? super T>> T best(Collection<T> xs) {
        return xs.stream().min(Comparator.naturalOrder()).orElseThrow();
    }
}