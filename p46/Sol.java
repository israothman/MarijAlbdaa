// Problem46Collections.java (Java 17)
import java.math.*;
import java.util.*;
record Product(String id,String name,BigDecimal price) {
    Product {
        if(id==null||id.isBlank()||name==null||name.isBlank()||price==null||price.signum()<0)throw new IllegalArgumentException();
    }
}
class ShoppingCart {
    private final Map<String,Product> p=new LinkedHashMap<>();
    private final Map<String,Integer> q=new LinkedHashMap<>();
    void add(Product x,int n) {
        if(n<=0)throw new IllegalArgumentException();
        Product old=p.get(x.id());
        if(old!=null&&(!old.name().equals(x.name())||old.price().compareTo(x.price())!=0))throw new IllegalArgumentException();
        p.putIfAbsent(x.id(),x);
        q.merge(x.id(),n,Math::addExact);
    }
    boolean remove(String id) {
        q.remove(id);
        return p.remove(id)!=null;
    }
    BigDecimal total() {
        BigDecimal t=BigDecimal.ZERO;
        for(var e:q.entrySet())t=t.add(p.get(e.getKey()).price().multiply(BigDecimal.valueOf(e.getValue())));
        return t;
    }
}