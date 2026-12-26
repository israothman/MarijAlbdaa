// Problem34Wildcards.java (Java 17)
import java.util.*;
class Product {
    final String sku;
    Product(String s) {
        sku=s;
    }
}
class BookProduct extends Product {
    BookProduct(String s) {
        super(s);
    }
}
class ProductWriter {
    static void add(List<? super Product> dest,List<? extends Product> src) {
        dest.addAll(src);
    }
}