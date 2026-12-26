// Problem10Reference.java (Java 17)
import java.util.*;
abstract class LibraryItem  {
    final String id,title;
    LibraryItem(String i,String t) {
        if(i==null||i.isBlank()||t==null||t.isBlank())throw new IllegalArgumentException();
        id=i;
        title=t;
    }
}
class Book extends LibraryItem  {
    Book(String i,String t) {
        super(i,t);
    }
}
class Library  {
    private final Map<String,LibraryItem> items=new HashMap<>();
    private final Set<String> borrowed=new HashSet<>();
    void add(LibraryItem x) {
        if(items.putIfAbsent(x.id,x)!=null)throw new IllegalArgumentException();
    }
    void borrow(String id) {
        if(!items.containsKey(id)||!borrowed.add(id))throw new IllegalStateException();
    }
    void giveBack(String id) {
        if(!borrowed.remove(id))throw new IllegalStateException();
    }
}